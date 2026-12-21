<template>
  <div class="conditions">
    <div
      v-for="(condition, index) in conditions"
      :key="rowKey(condition, index)"
      class="condition-row"
    >
      <div class="condition-line">
        <!-- The display number is this condition's position in this use case; the artifact key is its own. -->
        <span class="condition-number">{{ numberPrefix }}-{{ index + 1 }}</span>

        <!-- 4a1, 7a1: a row left empty is marked here, under the row, by the form around the list. -->
        <el-form-item class="condition-field" :prop="`${field}.${index}.condition`" :rules="wordingRules">
          <!-- A row just added: pick one of the team's conditions, or type a new one. -->
          <el-select
            v-if="condition.choosing"
            class="condition-picker"
            filterable
            allow-create
            default-first-option
            :placeholder="`Choose one of the team's ${label}s, or type a new one`"
            :disabled="!canEdit"
            @change="(value: number | string) => choose(index, value)"
          >
            <el-option
              v-for="option in availableOptions"
              :key="option.id"
              :label="optionLabel(option)"
              :value="option.id as number"
            />
          </el-select>

          <!-- A chosen row. Read-only once it names a stored condition (it has an id); only a new row can be typed into. -->
          <el-input
            v-else
            v-model="condition.condition"
            placeholder="Condition"
            :disabled="!canEdit || isStored(condition)"
          />
        </el-form-item>

        <span v-if="condition.artifactKey" class="condition-key">{{ condition.artifactKey }}</span>

        <div class="condition-actions">
          <el-button plain :disabled="!canEdit || index === 0" @click="move(index, -1)"
            >Up</el-button
          >
          <el-button
            plain
            :disabled="!canEdit || index === conditions.length - 1"
            @click="move(index, 1)"
            >Down</el-button
          >
          <el-button type="danger" plain :disabled="!canEdit" @click="remove(index)"
            >Remove</el-button
          >
        </div>
      </div>

      <!-- UC-DOC-create-use-case "Artifact keys": a new condition gets its key on its own row, named by the student or
           suggested from its wording. A held key that belongs to a condition of this kind offers that condition
           instead (4b1, 7b1), except the one a separate copy replaces, which would undo the copy. -->
      <el-form-item
        v-if="isNew(condition)"
        class="condition-field condition-key-row"
        :prop="`${field}.${index}.artifactKey`"
        :rules="keyRules(condition)"
      >
        <ArtifactKeyField
          :model-value="condition.artifactKey ?? ''"
          compact
          offer-condition-reuse
          :team-id="teamId"
          :type="kind"
          :content="condition.condition"
          :no-reuse-of="condition.replaces ?? null"
          :disabled="!canEdit"
          @update:model-value="(key: string) => (condition.artifactKey = key)"
          @use-condition="(holder: ArtifactKeyHolder) => useExisting(index, holder)"
        />
      </el-form-item>

      <!-- Extension 6b1: a stored condition is read-only here; a shared one also says which other use cases
           reference it. -->
      <div v-if="isStored(condition)" class="condition-note">
        <template v-if="isShared(condition)">
          Also used by
          <span v-for="(other, otherIndex) in condition.otherUseCases" :key="other.id">
            {{ other.artifactKey ? `${other.artifactKey}: ` : '' }}{{ other.title
            }}{{ otherIndex < (condition.otherUseCases?.length ?? 0) - 1 ? ', ' : '' }} </span
          >.
        </template>
        Its wording can't be changed from this use case.
        <!-- Extension 6b3: replace it, at the same position, with a new condition of the same wording. -->
        <el-button link type="primary" :disabled="!canEdit" @click="makeSeparateCopy(index)">
          Make a separate copy
        </el-button>
      </div>
    </div>

    <el-button type="primary" plain :disabled="!canEdit" @click="add">Add {{ label }}</el-button>
  </div>
</template>

<script setup lang="ts">
// The preconditions or postconditions of one use case (UC-DOC-create-use-case, UC-DOC-edit-use-case). Each row is
// an ordered reference to a team condition: picked from the team's existing conditions, or typed as a new one. A
// stored condition can't be reworded here, shared or not (BR-shared-condition-wording). The server ignores any wording
// sent with a stored condition, so this list only keeps the editor from offering a change that would be dropped. To
// reword one for this use case, the student makes a separate copy (extension 6b3), which is a new row and can be typed
// into until the save.
//
// The list sits inside an el-form whose model is the use case, and each row's wording and new key are form items, so an
// error shows under its row (4a1, 7a1). A form item's prop is a path into the use case, such as
// "preconditions.1.condition". Rows are keyed by identity (rowKey), so a row that moves keeps its form item and its
// message: an empty PRE-2 moved up shows "Type a precondition or choose one" as PRE-1, and the path follows it.
import { computed, inject, watch } from 'vue'
import { formContextKey, type FormItemRule } from 'element-plus'
import { findRequirementArtifactById } from '@/apis/ram'
import type { ArtifactKeyHolder, Condition, RequirementArtifact } from '@/apis/ram/types'
import ArtifactKeyField from '@/components/ArtifactKeyField.vue'
import { keyRule } from '@/utils/artifactFormRules'

const props = defineProps<{
  kind: 'PRECONDITION' | 'POSTCONDITION'
  // The use case's field this list edits, which starts each form item's prop path.
  field: 'preconditions' | 'postconditions'
  // The team's conditions of this kind, offered by the picker.
  options: RequirementArtifact[]
  canEdit: boolean
  // The team the keys are checked in.
  teamId: number | null | undefined
}>()

// The use case's list. It may be undefined before the use case is loaded, which reads as empty.
const model = defineModel<Condition[] | undefined>({ required: true })
const conditions = computed<Condition[]>({
  get: () => model.value ?? [],
  set: (rows) => {
    model.value = rows
  }
})

const label = computed(() => (props.kind === 'PRECONDITION' ? 'precondition' : 'postcondition'))
const numberPrefix = computed(() => (props.kind === 'PRECONDITION' ? 'PRE' : 'POST'))

// 4a, 7a: every row needs wording; a row whose picker was never used has none.
const wordingRules = computed<FormItemRule[]>(() => [
  {
    required: true,
    whitespace: true,
    message: `Type a ${label.value} or choose one`,
    trigger: 'blur'
  }
])

// "Artifact keys" (4a, 7a): a new row's key in the format the server checks, and not the key of another new row of this
// list. The message names no row number, which a move would make wrong: two new postconditions both keyed
// POST-order-paid both show "Another new postcondition has this key". The rules read the row itself, not its position.
function keyRules(condition: Condition): FormItemRule[] {
  return [
    keyRule({ key: () => condition.artifactKey, type: () => props.kind }),
    {
      validator: (_rule, _value, callback) => {
        const key = condition.artifactKey
        const repeated =
          !!key && conditions.value.some((other) => other !== condition && isNew(other) && other.artifactKey === key)
        callback(repeated ? new Error(`Another new ${label.value} has this key`) : undefined)
      },
      trigger: 'change'
    }
  ]
}

// A shared key involves two rows, but a form item checks only itself when its own key changes. So when any new row's
// key changes, or a row is added, moved or removed, every new row with a key is checked again. Two new postconditions
// keyed POST-order-paid both show "Another new postcondition has this key"; renaming the second to POST-order-shipped
// clears the first row's message too, and typing a third row's key to POST-order-paid marks the first again. A row
// with an empty key box is never checked here, so "Give it a name." waits for Save. The check runs after the DOM
// update (flush 'post'), when each moved row's form item already has its new path.
const form = inject(formContextKey, undefined)
watch(
  () => conditions.value.map((condition) => (isNew(condition) ? (condition.artifactKey ?? '') : null)),
  (keys) => {
    const keyed = keys.flatMap((key, index) => (key ? [`${props.field}.${index}.artifactKey`] : []))
    // An empty list would make validateField check every field of the form.
    if (!form || keyed.length === 0) return
    form.validateField(keyed).catch(() => undefined)
  },
  { flush: 'post' }
)

// The picker hides conditions already in this list, since the server refuses a repeated one.
const availableOptions = computed(() => {
  const used = new Set(
    conditions.value.map((condition) => condition.id).filter((id): id is number => id != null)
  )
  return props.options.filter((option) => option.id == null || !used.has(option.id))
})

// A row's key must follow the row, not its position: keyed by position, moving a new row would leave its half-used
// picker behind at the old position. A row with no id yet gets a client-side key of its own.
let nextClientKey = 0
function newClientKey() {
  nextClientKey += 1
  return `new-${nextClientKey}`
}

function rowKey(condition: Condition, index: number) {
  if (condition.id != null) return `id-${condition.id}`
  return condition.clientKey ?? `new-at-${index}`
}

function optionLabel(option: RequirementArtifact) {
  // A condition's wording is its content; it has no title of its own.
  return option.artifactKey ? `${option.artifactKey}: ${option.content}` : (option.content ?? '')
}

function isShared(condition: Condition) {
  return (condition.otherUseCases?.length ?? 0) > 0
}

// A row with an id names a stored condition, picked in this session or saved earlier; its wording is read-only.
function isStored(condition: Condition) {
  return condition.id != null
}

// A new condition past its picker: typed, or a separate copy. Only these carry a key the student chooses.
function isNew(condition: Condition) {
  return condition.id == null && !condition.choosing
}

function add() {
  conditions.value = [
    ...conditions.value,
    { condition: '', type: props.kind, choosing: true, clientKey: newClientKey() }
  ]
}

// The picker's value is a number when an existing condition was chosen, and the typed text when a new one was made.
function choose(index: number, value: number | string) {
  const rows = [...conditions.value]
  if (typeof value === 'number') {
    const option = props.options.find((candidate) => candidate.id === value)
    if (!option) return
    rows[index] = {
      id: option.id,
      artifactKey: option.artifactKey,
      condition: option.content ?? '',
      type: props.kind
    }
  } else {
    rows[index] = { condition: value, type: props.kind, artifactKey: '', clientKey: newClientKey() }
  }
  conditions.value = rows
}

// 4b1, 7b1: the condition holding the key replaces the new row, exactly as picking it from the list would. It is
// normally among the options; one created since they loaded is fetched.
async function useExisting(index: number, holder: ArtifactKeyHolder) {
  let option = props.options.find((candidate) => candidate.id === holder.id)
  if (!option && props.teamId) {
    try {
      option = (await findRequirementArtifactById(props.teamId, holder.id)).data
    } catch {
      return
    }
  }
  if (!option) return
  const rows = [...conditions.value]
  rows[index] = {
    id: option.id,
    artifactKey: option.artifactKey,
    condition: option.content ?? '',
    type: props.kind
  }
  conditions.value = rows
}

function move(index: number, offset: number) {
  const target = index + offset
  if (target < 0 || target >= conditions.value.length) return
  const rows = [...conditions.value]
  const [row] = rows.splice(index, 1)
  rows.splice(target, 0, row as Condition)
  conditions.value = rows
}

function remove(index: number) {
  // Removing only drops this use case's link; the condition stays for the team's other use cases.
  conditions.value = conditions.value.filter((_, rowIndex) => rowIndex !== index)
}

function makeSeparateCopy(index: number) {
  const rows = [...conditions.value]
  const original = rows[index]
  if (!original) return
  // No id: the server stores this as a new condition, which only this use case references. It starts with the same
  // wording, and the student may reword it until the save. It needs a key of its own, so its key box starts empty, and
  // it remembers the condition it replaces, which its key field never offers back.
  rows[index] = {
    condition: original.condition,
    type: props.kind,
    artifactKey: '',
    replaces: original.id ?? null,
    clientKey: newClientKey()
  }
  conditions.value = rows
}
</script>

<style scoped>
.conditions {
  display: flex;
  flex-direction: column;
  gap: 12px;
  margin-bottom: 12px;
}

.condition-line {
  display: grid;
  grid-template-columns: auto 1fr auto auto;
  gap: 8px;
  align-items: center;
}

.condition-number {
  font-weight: 600;
  min-width: 56px;
}

.condition-picker {
  width: 100%;
}

.condition-key {
  color: var(--el-text-color-secondary);
  font-size: 12px;
}

.condition-actions {
  display: flex;
  gap: 4px;
}

.condition-key-row {
  margin: 4px 0 0 64px;
}

/* A row's form items take no room of their own until one shows an error, which then gets the space under it. */
.condition-field {
  margin-bottom: 0;
}

.condition-field.is-error {
  margin-bottom: 18px;
}

.condition-note {
  margin: 4px 0 0 64px;
  color: var(--el-text-color-secondary);
  font-size: 12px;
}

@media (max-width: 768px) {
  .condition-line {
    grid-template-columns: 1fr;
  }

  .condition-note,
  .condition-key-row {
    margin-left: 0;
  }
}
</style>
