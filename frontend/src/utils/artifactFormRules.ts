// The el-form rules every requirement artifact form shares: the requirement dialog of the document editor, the create
// dialog an actor or business rule picker opens, the use case form and its new condition rows, and the glossary's
// create and rename dialogs.
// Extension 4a1 of UC-ART-create-artifact and UC-DOC-create-use-case asks for the nature and location of an input
// error, so each required field is marked with an asterisk from the start and its error shows under it. The server's
// 400 is the backstop. Design: docs/design/art.md, Key decisions, "Required fields are marked at their place".
//
// A form that passes { type: () => 'FUNCTIONAL_REQUIREMENT', key: () => 'FR-export-csv' } to keyRule gets no error;
// with key '' it gets "Give it a name.", and with 'FR-Export' the format rule.
import type { FormItemRule } from 'element-plus'
import { slugOf, slugProblem } from '@/utils/artifactKeys'

export const typeRule: FormItemRule = {
  required: true,
  message: 'Choose a type',
  trigger: 'change'
}

export const titleRule: FormItemRule = {
  required: true,
  whitespace: true,
  message: 'Title is required',
  trigger: 'blur'
}

export const contentRule: FormItemRule = {
  required: true,
  whitespace: true,
  message: 'Content is required',
  trigger: 'blur'
}

// The key's format, as the server checks it (4a): a slug of lowercase letters, digits and single hyphens after the
// type's prefix. The validator reads the key and type itself, since the key field's model is the full key.
export function keyRule(input: {
  key: () => string | null | undefined
  type: () => string
}): FormItemRule {
  return {
    required: true,
    validator: (_rule, _value, callback) => {
      const problem = slugProblem(slugOf(input.key(), input.type()))
      callback(problem ? new Error(problem) : undefined)
    },
    trigger: 'change'
  }
}
