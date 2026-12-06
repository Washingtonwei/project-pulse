<template>
  <el-form label-width="110px" style="padding-right: 30px" label-position="left">
    <!-- Email input with Tagify and helper text -->
    <el-form-item label="Email(s):" prop="email">
      <input name="input" ref="emailInputBox" />
      <!-- UC-STU-invite-students 4a1: the nature of the error, and each entry it is in. The tags are also marked. -->
      <el-alert
        v-if="malformedEntries.length > 0"
        type="error"
        :closable="false"
        show-icon
        title="These entries are not valid email addresses. Correct or remove them, then confirm again:"
        style="margin: 8px 0"
      >
        <ul style="margin: 4px 0; padding-left: 20px">
          <li v-for="entry in malformedEntries" :key="entry">{{ entry }}</li>
        </ul>
      </el-alert>
      <el-text size="small" type="info">
        Separate multiple emails with semicolons. Each address is emailed individually, so a whole
        course section can take a minute or two. Batches of about 20 keep each attempt short.
      </el-text>
    </el-form-item>

    <!-- Invite role -->
    <el-form-item label="Invite as:" prop="role">
      <el-radio-group v-model="inviteRole">
        <el-radio label="student">Student</el-radio>
        <el-radio label="instructor">Instructor</el-radio>
      </el-radio-group>
    </el-form-item>

    <!-- Actions -->
    <div style="display: flex; justify-content: end">
      <el-form-item>
        <el-button @click="$emit('close-dialog')"> Cancel </el-button>
        <el-button type="primary" @click="sendInvitations" :loading="submitting">
          Confirm
        </el-button>
      </el-form-item>
    </div>
  </el-form>

  <!-- Summary Dialog -->
  <el-dialog v-model="showSummary" title="Invitation Summary" width="500px">
    <div v-if="summaryData">
      <div v-if="summaryData.added && summaryData.added.length > 0">
        <h4>Added (existing users):</h4>
        <ul>
          <li v-for="email in summaryData.added" :key="email">{{ email }}</li>
        </ul>
      </div>
      <div v-if="summaryData.invited && summaryData.invited.length > 0">
        <h4>Invited (new users):</h4>
        <ul>
          <li v-for="email in summaryData.invited" :key="email">{{ email }}</li>
        </ul>
      </div>
      <div v-if="summaryData.failed && summaryData.failed.length > 0">
        <h4>Could not be emailed (please invite these again):</h4>
        <ul>
          <li v-for="email in summaryData.failed" :key="email">{{ email }}</li>
        </ul>
      </div>
      <div v-if="summaryData.alreadyExists && summaryData.alreadyExists.length > 0">
        <!-- The same group means different things by role: a student who has an account (UC-STU-invite-students 8b),
             an instructor already teaching this course section (UC-INS-invite-instructors 10b). -->
        <h4 v-if="summaryRole === 'instructor'">
          Already an instructor of this course section (not added again):
        </h4>
        <h4 v-else>Already has an account (not invited again):</h4>
        <ul>
          <li v-for="email in summaryData.alreadyExists" :key="email">{{ email }}</li>
        </ul>
      </div>
      <!-- UC-INS-invite-instructors 10c: for example a student's address typed into the instructor batch. -->
      <div v-if="summaryData.notAnInstructor && summaryData.notAnInstructor.length > 0">
        <h4>Not an instructor's account (not added or invited):</h4>
        <ul>
          <li v-for="email in summaryData.notAnInstructor" :key="email">{{ email }}</li>
        </ul>
      </div>
    </div>
    <template #footer>
      <el-button type="primary" @click="closeSummary()">OK</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { onMounted, onUnmounted, ref } from 'vue'
import Tagify from '@yaireo/tagify'
import '@yaireo/tagify/dist/tagify.css' // Don't forget to import the CSS file
import { sendEmailInvitationsToStudents, inviteOrAddInstructors } from '@/apis/section'
import { ElMessage, ElMessageBox } from 'element-plus'
import type {
  InviteOrAddInstructorsResponse,
  SendEmailInvitationsResponse
} from '@/apis/section/types'
import {
  countDistinctEmailAddresses,
  findMalformedEmailAddresses,
  trimEmailAddresses
} from '@/utils/emailAddress'

const { courseId, sectionId } = defineProps<{
  courseId: number
  sectionId: number
}>()

const emit = defineEmits(['close-dialog'])
const emailInputBox = ref<HTMLInputElement | null>(null)
const inviteRole = ref<'student' | 'instructor'>('student')
const submitting = ref(false) // To prevent multiple submissions
const showSummary = ref<boolean>(false)
const summaryData = ref<any>(null)
// The role the summary answers for, kept apart from the radio button, which the course admin may change later.
const summaryRole = ref<'student' | 'instructor'>('student')
const malformedEntries = ref<string[]>([]) // Listed under the input (UC-STU-invite-students 4a1)

const MALFORMED_TAG_CLASS = 'invite-tag--malformed'

let tagify: Tagify | null = null

onMounted(async () => {
  emailInputBox.value?.focus() // Not working
  // Split tags by semicolon. No Tagify `pattern` option: Tagify would drop a failing tag as it is typed, losing the
  // input the course admin is meant to correct (4a2), and the check on Confirm would see only the good tags.
  tagify = new Tagify(emailInputBox.value!, {
    delimiters: ';'
  })
  // These three fire as each tag changes. Tagify's own 'change' event waits for the input to lose focus
  // (onChangeAfterBlur), so it would leave the alert stale while the course admin is still typing.
  tagify.on('add', dropCorrectedEntries)
  tagify.on('remove', dropCorrectedEntries)
  tagify.on('edit:updated', dropCorrectedEntries)
})

// Keeps the 4a1 alert and the tag marks in step with the tags, so an entry the course admin has corrected or removed
// stops being listed without another Confirm. For example, after Confirm lists 'john.doe.tcu.edu', editing that tag
// to 'john.doe@tcu.edu' leaves no tag reading 'john.doe.tcu.edu', so the entry and the alert go. Only entries already
// listed can go: a new bad tag typed afterwards is not checked here; the next Confirm lists it.
function dropCorrectedEntries() {
  if (!tagify || malformedEntries.value.length === 0) return
  const present = new Set(trimEmailAddresses(tagify.value.map((tag) => tag.value)))
  malformedEntries.value = malformedEntries.value.filter((entry) => present.has(entry))
  markMalformedTags(malformedEntries.value)
}

// Clean up when the component is unmounted
onUnmounted(() => {
  tagify?.removeAllTags()
  tagify?.destroy()
  tagify = null
})

// Marks each tag whose trimmed value is in `malformed` and unmarks every other one, so a tag the course admin has
// corrected loses its mark on the next Confirm. Only a CSS class is added: Tagify's own invalid state would take the
// tag out of tagify.value, and the next Confirm would then send a batch without it.
function markMalformedTags(malformed: string[]) {
  if (!tagify) return
  const bad = new Set(malformed)
  for (const tagElm of tagify.getTagElms()) {
    const value = tagify.getSetTagData(tagElm)?.value ?? ''
    tagElm.classList.toggle(MALFORMED_TAG_CLASS, bad.has(value.trim()))
  }
}

async function sendInvitations() {
  if (submitting.value) return

  // Read from Tagify itself rather than from a list kept by its add and remove callbacks, which an in-place edit of
  // a tag does not update. For example, the tags 'v.gordon@abc.edu' and ' john.doe.tcu.edu' read as those two
  // entries, and trimming leaves ['v.gordon@abc.edu', 'john.doe.tcu.edu'].
  const entries = trimEmailAddresses((tagify?.value ?? []).map((tag) => tag.value))
  if (entries.length === 0) {
    ElMessage.error('Please enter at least one email address')
    return
  }

  // Step 5 and extension 4a: with the entries above, 'john.doe.tcu.edu' is listed and its tag marked, and nothing is
  // sent. The input is kept as it is for the course admin to correct.
  const malformed = findMalformedEmailAddresses(entries)
  markMalformedTags(malformed)
  malformedEntries.value = malformed
  if (malformed.length > 0) return

  // Steps 6 and 7: the count, then Send or Back to edit. Closing the box is Back to edit too; either way the input
  // stays as it is. The count drops repeats that differ only in case, so 'A.Lee@abc.edu' and 'a.lee@abc.edu' are 1.
  const count = countDistinctEmailAddresses(entries)
  const send = await ElMessageBox.confirm(
    `Send invitations to ${count} ${count === 1 ? 'address' : 'addresses'}?`,
    'Confirm invitations',
    { confirmButtonText: 'Send', cancelButtonText: 'Back to edit', type: 'info' }
  )
    .then(() => true)
    .catch(() => false)
  if (!send || submitting.value) return

  submitting.value = true

  try {
    // The entries are sent trimmed but not lowercased, so a refusal from the server lists them as typed.
    if (inviteRole.value === 'student') {
      // The summary is shown for students too, because an address the mail server rejects is reported here
      // rather than failing the whole batch, and the course admin has to see which ones to invite again.
      const response: SendEmailInvitationsResponse = await sendEmailInvitationsToStudents(
        courseId,
        sectionId,
        entries
      )
      summaryData.value = response.data
      summaryRole.value = 'student'
      showSummary.value = true
    } else {
      const response: InviteOrAddInstructorsResponse = await inviteOrAddInstructors(
        courseId,
        sectionId,
        entries
      )
      summaryData.value = response.data
      summaryRole.value = 'instructor'
      showSummary.value = true
    }
  } catch (error: any) {
    // The interceptor in utils/request.ts has already toasted every failure, a network error included, so nothing
    // here toasts again. The one case handled is the server's own check (4a) refusing the batch: a 400 whose data
    // lists the malformed entries, which are listed and marked as the page's check would have. That is reached only
    // by an entry the page's pattern let through, which the two copies of the pattern should prevent; both routes
    // check. Any other failure leaves the form as it is. A student's address in an instructor batch is not a failure:
    // it comes back in the summary under notAnInstructor (UC-INS-invite-instructors 10c).
    const data = error?.response?.data?.data
    if (error?.response?.status === 400 && Array.isArray(data)) {
      malformedEntries.value = data
      markMalformedTags(data)
    }
  } finally {
    submitting.value = false
  }
}

// Close the dialog
function closeSummary() {
  showSummary.value = false
  emit('close-dialog')
}
</script>

<style lang="scss" scoped>
// Tagify builds its tags outside Vue's template, so they carry no scoped attribute and need :deep
:deep(.tagify__tag.invite-tag--malformed) {
  --tag-bg: var(--el-color-danger-light-8);
  --tag-hover: var(--el-color-danger-light-7);
  --tag-text-color: var(--el-color-danger);
}
</style>
