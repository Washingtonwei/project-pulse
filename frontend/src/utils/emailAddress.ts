// The email format of UC-STU-invite-students (its Associated Information): one @, at least one character on each
// side, and no whitespace or ; anywhere. The server checks the same pattern in UserInvitationService and is the
// authority; this copy lets the invite form mark a bad entry where it sits, before anything is sent.
// For example, 'john.doe@tcu.edu' passes, 'john.doe.tcu.edu' fails (no @), and 'john.doe@tcu.edu f.smith@tcu.edu'
// fails (two addresses with no semicolon between them read as one entry holding a space).
export const EMAIL_ADDRESS_PATTERN = /^[^\s@;]+@[^\s@;]+$/

/**
 * Trims each entry and drops the empty ones, the way the server does before it checks the format.
 *
 * For example, [' A.Lee@abc.edu ', '', 'a.lee@abc.edu'] becomes ['A.Lee@abc.edu', 'a.lee@abc.edu']: the case is kept,
 * so an entry the server refuses is listed as the course admin typed it.
 */
export function trimEmailAddresses(entries: string[]): string[] {
  return entries.map((entry) => entry.trim()).filter((entry) => entry !== '')
}

/** The trimmed entries that are not a single email address, each once, in input order. */
export function findMalformedEmailAddresses(entries: string[]): string[] {
  const malformed = trimEmailAddresses(entries).filter(
    (entry) => !EMAIL_ADDRESS_PATTERN.test(entry)
  )
  return [...new Set(malformed)]
}

/**
 * The number of addresses the server will invite (UC-STU-invite-students step 6): the trimmed entries, with repeats
 * that differ only in case counted once, as the server lowercases before it drops repeats.
 *
 * For example, ['A.Lee@abc.edu', ' a.lee@abc.edu', 'v.gordon@abc.edu', ''] counts 2. An address that turns out to
 * have an account already is still counted, since the page cannot know that before sending; the summary reports it.
 * A malformed entry would be counted too, so the invite form calls this only once findMalformedEmailAddresses is empty.
 */
export function countDistinctEmailAddresses(entries: string[]): number {
  return new Set(trimEmailAddresses(entries).map((entry) => entry.toLowerCase())).size
}
