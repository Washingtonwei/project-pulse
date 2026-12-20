<template>
  <div class="ram-glossary">
    <el-page-header content="Glossary" @back="goBack" />

    <el-alert
      v-if="!hasTeam"
      type="warning"
      show-icon
      :title="isInstructor ? 'No team selected' : 'No team assigned'"
      :description="
        isInstructor
          ? 'Select a team to view and manage glossary terms.'
          : 'Ask your instructor to assign you to a team before authoring glossary terms.'
      "
    />

    <el-skeleton v-else-if="loading" :rows="6" animated />

    <div v-else class="ram-glossary__layout">
      <el-card class="ram-glossary__sidebar" shadow="never">
        <template #header>
          <div class="sidebar-header">
            <span>Glossary</span>
            <el-button type="primary" plain size="small" @click="openCreate">
              New
            </el-button>
          </div>
        </template>

        <el-input
          v-model="searchText"
          placeholder="Search term"
          clearable
          @input="filterList"
          class="search"
        />

        <el-menu
          class="glossary-menu"
          :default-active="String(selectedTermId || '')"
          @select="handleSelect"
        >
          <el-menu-item v-for="item in filteredTerms" :key="item.id" :index="String(item.id)">
            <span class="menu-title" :title="item.title">{{ item.title }}</span>
          </el-menu-item>
        </el-menu>
        <el-empty v-if="!filteredTerms.length" description="No glossary terms yet." />
      </el-card>

      <el-card class="ram-glossary__content" shadow="never">
        <template #header>
          <div class="content-header">
            <div>
              <h2>{{ currentTerm.title || 'Glossary Term' }}</h2>
              <div class="meta" v-if="currentTerm.artifactKey">
                {{ currentTerm.artifactKey }}
              </div>
            </div>
            <div class="content-actions">
              <el-button
                type="primary"
                :disabled="!selectedTermId"
                :loading="saving"
                @click="saveDefinition"
              >
                Save Definition
              </el-button>
            </div>
          </div>
        </template>

        <el-empty
          v-if="!selectedTermId"
          description="Select a term on the left or create a new one."
        />

        <div v-else class="term-body">
          <el-form label-width="140px">
            <el-form-item label="Term">
              <el-input v-model="currentTerm.title" disabled />
              <el-button type="primary" text @click="openRename">Rename</el-button>
            </el-form-item>
            <el-form-item label="Definition">
              <el-input
                v-model="currentTerm.content"
                type="textarea"
                :autosize="{ minRows: 6 }"
                placeholder="Define the term"
              />
            </el-form-item>
            <el-form-item label="Notes">
              <el-input
                v-model="currentTerm.notes"
                type="textarea"
                :autosize="{ minRows: 2 }"
                placeholder="Optional notes"
              />
            </el-form-item>
          </el-form>
        </div>
      </el-card>
    </div>

    <el-dialog v-model="createDialogVisible" title="New Glossary Term" width="480px">
      <el-form label-width="120px">
        <el-form-item label="Term">
          <el-input v-model="newTerm.title" placeholder="Term name" maxlength="1000" show-word-limit />
        </el-form-item>
        <el-form-item label="Definition">
          <el-input v-model="newTerm.content" type="textarea" :autosize="{ minRows: 4 }" />
        </el-form-item>
        <!-- UC-GLO-create-term: the term's key, named by the student or suggested from the term and definition. -->
        <el-form-item label="Key">
          <ArtifactKeyField
            ref="createKeyField"
            v-model="newTermKey"
            :team-id="effectiveTeamId"
            type="GLOSSARY_TERM"
            :title="newTerm.title"
            :content="newTerm.content"
            @open-holder="openHolder"
          />
        </el-form-item>
        <el-form-item label="Notes">
          <el-input v-model="newTerm.notes" type="textarea" :autosize="{ minRows: 2 }" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="createDialogVisible = false">Cancel</el-button>
        <el-button type="primary" :loading="saving" @click="createTerm">Create</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="renameDialogVisible" title="Rename Term" width="420px">
      <el-form label-width="120px">
        <el-form-item label="New term">
          <el-input v-model="renameValue" placeholder="New term name" maxlength="1000" show-word-limit />
        </el-form-item>
        <!-- UC-GLO-rename-term: renaming the term leaves its key alone; changing the slug here is a deliberate rename. -->
        <el-form-item label="Key">
          <ArtifactKeyField
            ref="renameKeyField"
            v-model="renameKey"
            :team-id="effectiveTeamId"
            type="GLOSSARY_TERM"
            :title="renameValue"
            :content="currentTerm.content"
            :self-id="selectedTermId"
            :original-key="currentTerm.artifactKey ?? null"
            @open-holder="openHolder"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="renameDialogVisible = false">Cancel</el-button>
        <el-button type="primary" :loading="saving" @click="renameTerm">Rename</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserInfoStore } from '@/stores/userInfo'
import type { Student } from '@/apis/student/types'
import type { ArtifactKeyHolder, RequirementArtifact } from '@/apis/ram/types'
import ArtifactKeyField from '@/components/ArtifactKeyField.vue'
import { slugOf, slugProblem } from '@/utils/artifactKeys'
import {
  searchRequirementArtifacts,
  createGlossaryTerm,
  getGlossaryTermById,
  updateGlossaryTermDefinition,
  renameGlossaryTerm
} from '@/apis/ram'

const route = useRoute()
const router = useRouter()
const userInfoStore = useUserInfoStore()

const isInstructor = computed(() => userInfoStore.isInstructor)
const studentTeamId = computed(() => (userInfoStore.userInfo as Student | null)?.teamId ?? null)
const routeTeamId = computed(() => {
  const raw = route.query.teamId
  const value = Array.isArray(raw) ? raw[0] : raw
  const parsed = Number(value)
  return Number.isFinite(parsed) && parsed > 0 ? parsed : null
})
const effectiveTeamId = computed(() =>
  isInstructor.value ? routeTeamId.value : studentTeamId.value
)
const hasTeam = computed(() => Boolean(effectiveTeamId.value))
const ramQuery = computed(() =>
  isInstructor.value && effectiveTeamId.value
    ? { teamId: String(effectiveTeamId.value) }
    : undefined
)

const loading = ref(false)
const saving = ref(false)
const searchText = ref('')

const glossaryTerms = ref<RequirementArtifact[]>([])
const filteredTerms = ref<RequirementArtifact[]>([])
const selectedTermId = ref<number | null>(null)

const currentTerm = ref<RequirementArtifact>({
  type: 'GLOSSARY_TERM',
  title: '',
  content: ''
})

const createDialogVisible = ref(false)
const renameDialogVisible = ref(false)
const newTerm = ref<RequirementArtifact>({
  type: 'GLOSSARY_TERM',
  title: '',
  content: ''
})
const renameValue = ref('')
// The keys the two dialogs edit (UC-GLO-create-term, UC-GLO-rename-term).
const newTermKey = ref('')
const renameKey = ref('')
const createKeyField = ref<InstanceType<typeof ArtifactKeyField>>()
const renameKeyField = ref<InstanceType<typeof ArtifactKeyField>>()

function goBack() {
  router.push({ name: 'ram-documents', query: ramQuery.value })
}

async function loadGlossary() {
  if (!effectiveTeamId.value) return
  try {
    const result = await searchRequirementArtifacts(
      effectiveTeamId.value,
      { page: 0, size: 200, sort: 'title,asc' },
      { type: 'GLOSSARY_TERM' }
    )
    glossaryTerms.value = result.data.content
    filterList()
  } catch {
  }
}

function filterList() {
  const query = searchText.value.trim().toLowerCase()
  if (!query) {
    filteredTerms.value = [...glossaryTerms.value]
    return
  }
  filteredTerms.value = glossaryTerms.value.filter((item) => item.title.toLowerCase().includes(query))
}

async function handleSelect(id: string) {
  if (!effectiveTeamId.value) return
  selectedTermId.value = Number(id)
  try {
    const result = await getGlossaryTermById(effectiveTeamId.value, selectedTermId.value)
    currentTerm.value = result.data
  } catch {
  }
}

function openCreate() {
  newTerm.value = { type: 'GLOSSARY_TERM', title: '', content: '' }
  newTermKey.value = ''
  createDialogVisible.value = true
}

async function createTerm() {
  if (!effectiveTeamId.value) return
  if (!newTerm.value.title.trim() || !newTerm.value.content.trim()) {
    ElMessage.warning('Term and definition are required')
    return
  }
  if (!keyIsWellFormed(newTermKey.value)) return
  saving.value = true
  try {
    // 4b: another artifact of the team holding the key, asked again now; the field shows it.
    if (await createKeyField.value?.recheck()) return
    const payload = { ...newTerm.value, type: 'GLOSSARY_TERM', artifactKey: newTermKey.value }
    const result = await createGlossaryTerm(effectiveTeamId.value, payload)
    glossaryTerms.value.unshift(result.data)
    filterList()
    selectedTermId.value = result.data.id || null
    currentTerm.value = result.data
    createDialogVisible.value = false
    ElMessage.success(`${result.data.artifactKey} created`)
  } catch (error) {
    // The interceptor has shown the message; if a teammate took the key meanwhile (8a), checking again shows who.
    void createKeyField.value?.recheck()
  } finally {
    saving.value = false
  }
}

function openRename() {
  renameValue.value = currentTerm.value.title || ''
  renameKey.value = currentTerm.value.artifactKey ?? ''
  renameDialogVisible.value = true
}

async function renameTerm() {
  if (!effectiveTeamId.value || !selectedTermId.value) return
  if (!renameValue.value.trim()) {
    ElMessage.warning('Term is required')
    return
  }
  if (!keyIsWellFormed(renameKey.value)) return
  const termId = selectedTermId.value
  saving.value = true
  try {
    // 4c: a new key another artifact holds, asked again now; the term's own key reads as free.
    if (await renameKeyField.value?.recheck()) return
    // The key it was opened with renames nothing; a different one renames the key too (UC-GLO-rename-term). The
    // content goes along only because the request is validated as a whole; the rename stores the title and key alone.
    const payload = {
      type: 'GLOSSARY_TERM',
      artifactKey: renameKey.value,
      title: renameValue.value,
      content: currentTerm.value.content,
      notes: currentTerm.value.notes,
      version: currentTerm.value.version ?? null
    }
    const result = await renameGlossaryTerm(effectiveTeamId.value, selectedTermId.value, payload)
    currentTerm.value = result.data
    const idx = glossaryTerms.value.findIndex((term) => term.id === selectedTermId.value)
    if (idx >= 0) glossaryTerms.value[idx] = result.data
    filterList()
    renameDialogVisible.value = false
    ElMessage.success('Glossary term renamed')
  } catch (error: any) {
    // 8b: a teammate saved the term since it was read. The dialog stays open on the current name and key (step 3).
    if (error?.response?.status === 409) {
      const current = await showCurrentTerm(termId)
      if (current) {
        renameValue.value = current.title || ''
        renameKey.value = current.artifactKey ?? ''
      }
      warnStale(current, termId)
      return
    }
    void renameKeyField.value?.recheck()
  } finally {
    saving.value = false
  }
}

// 4a, 4b: the key's format, as the server checks it; the field already shows what is wrong.
function keyIsWellFormed(key: string) {
  const problem = slugProblem(slugOf(key, 'GLOSSARY_TERM'))
  if (problem) ElMessage.warning(`Artifact key: ${problem}`)
  return !problem
}

// 4b2, 4c: a held key's term is opened in the glossary itself; a holder of another type is named, since the glossary
// shows only terms.
async function openHolder(holder: ArtifactKeyHolder) {
  if (holder.type !== 'GLOSSARY_TERM') {
    ElMessage.info(`${holder.artifactKey} is ${holder.title ? `"${holder.title}"` : 'another artifact'} of your team.`)
    return
  }
  createDialogVisible.value = false
  renameDialogVisible.value = false
  await handleSelect(String(holder.id))
}

// Puts a term the server returned into the list, and into the page only if it is still the open term: a save or a
// re-read of term 12 that answers after the student has opened term 15 must not overwrite term 15's fields.
function showTerm(term: RequirementArtifact) {
  const idx = glossaryTerms.value.findIndex((item) => item.id === term.id)
  if (idx >= 0) glossaryTerms.value[idx] = term
  filterList()
  if (selectedTermId.value === term.id) currentTerm.value = term
}

// After a refused save (9a, 8b): reads term termId again and shows it, so the next save sends the version a
// teammate's save left. For example, Ben saves at version 3 after Ana's save made it 4: the page now shows Ana's text
// at version 4. Returns the current term, or null if it could not be read (it may have been deleted meanwhile).
async function showCurrentTerm(termId: number): Promise<RequirementArtifact | null> {
  if (!effectiveTeamId.value) return null
  try {
    const result = await getGlossaryTermById(effectiveTeamId.value, termId)
    showTerm(result.data)
    return result.data
  } catch {
    return null
  }
}

// Said after the shared toast, which carries the server's generic conflict message, to say what the page did. Each
// case says only what is true: the current text is on screen only if the re-read worked and the term is still open.
function warnStale(current: RequirementArtifact | null, termId: number) {
  if (!current) {
    ElMessage.warning('Someone else changed this term, and its latest version could not be loaded. Reload the page.')
  } else if (selectedTermId.value !== termId) {
    ElMessage.warning(`Your change to ${current.title} was not saved: someone else changed it first.`)
  } else {
    ElMessage.warning('Someone else changed this term. Its current text is now shown; reapply your change.')
  }
}

async function saveDefinition() {
  if (!effectiveTeamId.value || !selectedTermId.value) return
  const termId = selectedTermId.value
  saving.value = true
  try {
    // The save stores the content and notes; the type, key and title go along because the request is validated as a
    // whole. The version is the one this page last read, so a teammate's save in between is refused (9a).
    const payload = {
      type: 'GLOSSARY_TERM',
      artifactKey: currentTerm.value.artifactKey,
      title: currentTerm.value.title,
      content: currentTerm.value.content,
      notes: currentTerm.value.notes,
      version: currentTerm.value.version ?? null
    }
    const result = await updateGlossaryTermDefinition(effectiveTeamId.value, termId, payload)
    showTerm(result.data)
    ElMessage.success('Definition saved')
  } catch (error: any) {
    // 9a: a teammate saved the term since it was read. The fields stay editable on the current term (step 5).
    if (error?.response?.status === 409) {
      warnStale(await showCurrentTerm(termId), termId)
    }
  } finally {
    saving.value = false
  }
}

async function ensureGlossaryLoaded() {
  if (!effectiveTeamId.value) return
  loading.value = true
  try {
    await loadGlossary()
  } finally {
    loading.value = false
  }
}

onMounted(async () => {
  await ensureGlossaryLoaded()
})

watch(
  () => effectiveTeamId.value,
  async (value, previous) => {
    if (!value || value === previous) return
    await ensureGlossaryLoaded()
  }
)
</script>

<style scoped>
.ram-glossary {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.ram-glossary :deep(.el-input__inner),
.ram-glossary :deep(.el-textarea__inner) {
  font-family: inherit;
}

.ram-glossary__layout {
  display: grid;
  grid-template-columns: 280px 1fr;
  gap: 16px;
  align-items: stretch;
}

.ram-glossary__sidebar {
  min-height: 400px;
  height: calc(100vh - 170px);
  overflow: auto;
}

.ram-glossary__content {
  height: calc(100vh - 170px);
  overflow: auto;
}

.sidebar-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.search {
  margin-bottom: 12px;
}

.glossary-menu {
  border-right: none;
}

/* Element Plus gives a menu item a fixed height and no wrapping; a long term wraps instead of being cut off. */
.glossary-menu :deep(.el-menu-item) {
  height: auto;
  min-height: 44px;
  padding-top: 10px;
  padding-bottom: 10px;
  line-height: 1.4;
  white-space: normal;
}

.menu-title {
  font-weight: 600;
  min-width: 0;
  overflow-wrap: anywhere;
  /* A name can be 1,000 characters; past three lines it ends in an ellipsis, and the tooltip holds the full name. */
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 3;
  line-clamp: 3;
  overflow: hidden;
}

.content-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 16px;
}

.content-actions {
  display: flex;
  gap: 8px;
}

.meta {
  font-size: 12px;
  color: #6b7280;
}

.term-body {
  margin-top: 12px;
}

@media (max-width: 960px) {
  .ram-glossary__layout {
    grid-template-columns: 1fr;
  }

  .ram-glossary__sidebar,
  .ram-glossary__content {
    height: auto;
  }
}
</style>
