export type DocumentType =
  | 'VISION_SCOPE'
  | 'USE_CASES'
  | 'USER_STORIES'
  | 'BUSINESS_RULES'
  | 'SRS'
  | 'GLOSSARY'
  | 'ARCHITECTURAL_DESIGN'

export type DocumentStatus = 'DRAFT' | 'SUBMITTED' | 'RETURNED'

export interface PaginationParams {
  page: number
  size: number
  sort?: string
}

export interface Page<T> {
  content: T[]
  pageable: {
    sort: {
      sorted: boolean
      unsorted: boolean
      empty: boolean
    }
    pageNumber: number
    pageSize: number
    offset: number
    unpaged: boolean
    paged: boolean
  }
  totalElements: number
  totalPages: number
  last: boolean
  size: number
  number: number
  sort: {
    sorted: boolean
    unsorted: boolean
    empty: boolean
  }
  numberOfElements: number
  first: boolean
  empty: boolean
}

export interface ApiResult<T> {
  flag: boolean
  code: number
  message: string
  data: T
}

export const REQUIREMENT_ARTIFACT_TYPES = [
  'GLOSSARY_TERM',
  'BUSINESS_PROBLEM',
  'BUSINESS_OPPORTUNITY',
  'BUSINESS_OBJECTIVE',
  'SUCCESS_METRIC',
  'RISK',
  'BUSINESS_ASSUMPTION',
  'BUSINESS_DEPENDENCY',
  'ASSUMPTION',
  'DEPENDENCY',
  'STAKEHOLDER',
  'EXTERNAL_SYSTEM',
  'BUSINESS_RULE',
  'FUNCTIONAL_REQUIREMENT',
  'FEATURE',
  'USE_CASE',
  'PRECONDITION',
  'POSTCONDITION',
  'USER_STORY',
  'QUALITY_ATTRIBUTE',
  'USER_INTERFACE',
  'SOFTWARE_INTERFACE',
  'HARDWARE_INTERFACE',
  'COMMUNICATIONS_INTERFACE',
  'OPERATING_ENVIRONMENT',
  'CONSTRAINT',
  'DATA_REQUIREMENT',
  'KEY_DECISION',
  'QUALITY_SCENARIO',
  'TECHNICAL_RISK',
  'TECHNICAL_DEBT'
] as const

export const PRIORITIES = ['LOW', 'MEDIUM', 'HIGH', 'CRITICAL'] as const

// The following interfaces define the structure of the data returned by the RAM API endpoints and the requests sent to them.
// They are consistent with the backend RAM DTOs.

export interface PeerEvaluationUserRef {
  id: number
  name: string
}

export interface RequirementDocumentSectionLock {
  locked: boolean
  documentSectionId: number
  lockedBy?: PeerEvaluationUserRef | null
  lockedAt?: string | null
  expiresAt?: string | null
  reason?: string | null
}

export interface RequirementArtifactSummary {
  id?: number
  type: string
  artifactKey?: string | null
  title: string
  content: string
  priority?: string | null
  // Response only: the type of the document holding the artifact's home section (BR-artifact-home). A create never
  // sends it, since the artifact's type alone names its home.
  homeDocumentType?: DocumentType | null
  notes?: string | null
  // Optimistic-lock version (DI-concurrency-control): an update sends back the version it was read at.
  version?: number | null
}

export interface RequirementArtifact extends RequirementArtifactSummary {
  createdAt?: string | null
  updatedAt?: string | null
  createdBy?: PeerEvaluationUserRef | null
  updatedBy?: PeerEvaluationUserRef | null
}

export interface RequirementDocumentSection {
  id: number
  sectionKey: string
  type: string
  title: string
  content?: string | null
  requirementArtifacts?: RequirementArtifactSummary[]
  // The artifact types a LIST section holds, in template order (BR-artifact-home); empty for a RICH_TEXT section.
  artifactTypes?: string[]
  guidance?: string | null
  createdAt?: string | null
  updatedAt?: string | null
  version?: number | null
  lock?: RequirementDocumentSectionLock | null
}

export interface RequirementDocumentSummary {
  id: number
  type: DocumentType
  teamId: number
  documentKey: string
  title: string
  status: DocumentStatus
  version: number
}

export interface RequirementDocument {
  id: number
  type: DocumentType
  teamId: number
  documentKey: string
  title: string
  sections: RequirementDocumentSection[]
  status: DocumentStatus
  version: number
}

// Response and request interfaces for RAM API endpoints
export interface SearchDocumentsResponse extends ApiResult<Page<RequirementDocumentSummary>> {}

export interface FindDocumentByIdResponse extends ApiResult<RequirementDocument> {}
export interface FindDocumentSectionByIdResponse extends ApiResult<RequirementDocumentSection> {}

export interface CreateRequirementDocumentRequest {
  type: DocumentType
}

export interface CreateDocumentResponse extends ApiResult<RequirementDocument> {}

// The document section save stores the section's own content only; its items are requirement artifacts, created and
// edited through the requirement artifact endpoints (UC-DOC-edit-document).
export interface UpdateDocumentSectionRequest {
  type?: string
  content?: string
  version?: number | null
}

export interface UpdateDocumentSectionResponse extends ApiResult<RequirementDocumentSection> {}

export interface LockDocumentSectionRequest {
  reason?: string
}

export interface GetDocumentSectionLockResponse extends ApiResult<RequirementDocumentSectionLock> {}

export interface LockDocumentSectionResponse extends ApiResult<RequirementDocumentSectionLock> {}

export interface SearchRequirementArtifactsResponse extends ApiResult<Page<RequirementArtifact>> {}

export interface RequirementArtifactResponse extends ApiResult<RequirementArtifact> {}

// One reference that blocks a requirement artifact's delete (UC-ART-delete-artifact step 4, 4a). id, artifactKey and
// title are those of the link's other end; a use case naming it as an actor is a link from the use case's own artifact.
export interface ArtifactReferrer {
  id: number
  artifactKey: string
  title: string
  // LINK_FROM: the artifact being deleted is the link's source; LINK_TO: its target.
  relation: 'LINK_FROM' | 'LINK_TO'
  linkType: string | null
}

export interface ArtifactReferrersResponse extends ApiResult<ArtifactReferrer[]> {}

// The artifact of the team that holds an artifact key (UC-ART-create-artifact, "Artifact key rules"): the key-holder
// lookup's answer, and the data of a refusal for a key in use (4b, 8c). For example:
//   { id: 9, artifactKey: 'FR-user-authentication', title: 'User authentication', type: 'FUNCTIONAL_REQUIREMENT' }
export interface ArtifactKeyHolder {
  id: number
  artifactKey: string
  title: string
  type: string
}

export interface ArtifactKeyHolderResponse extends ApiResult<ArtifactKeyHolder | null> {}

// A press of Suggest: what the student has written so far. Either field may be blank, not both.
export interface ArtifactKeySuggestionRequest {
  type: string
  title?: string | null
  content?: string | null
}

// The answer: a key, or none. aiAvailable false means the AI proxy is unavailable, so the field says so; true with no
// key means the model answered with nothing usable. For example { artifactKey: 'FR-export-csv', aiAvailable: true }.
export interface ArtifactKeySuggestion {
  artifactKey: string | null
  aiAvailable: boolean
}

export interface ArtifactKeySuggestionResponse extends ApiResult<ArtifactKeySuggestion> {}

export interface DeleteRequirementArtifactResponse extends ApiResult<null> {}

// The following interfaces define the structure of Use Cases and Glossary Terms, which are specific types of Requirement Artifacts.
// Another use case that references the same precondition or postcondition (extension 6b1 of UC-DOC-edit-use-case).
export interface OtherUseCase {
  id: number
  artifactKey?: string | null
  title: string
}

// A use case's precondition or postcondition. In a request the server reads only id (an existing team condition, or
// absent for a new one) and condition (the wording); the rest is response only.
export interface Condition {
  id?: number
  artifactKey?: string | null
  condition: string
  type: string
  priority?: string | null
  notes?: string | null
  otherUseCases?: OtherUseCase[]
  // Client only, never sent: a new row whose picker is still open, a stable key for a row with no id yet, so that
  // reordering moves the row's own editor with it, and, for a separate copy (6b3), the id of the condition it replaces.
  choosing?: boolean
  clientKey?: string
  replaces?: number | null
}

export interface UseCaseExtensionStep {
  id?: number
  actor: string
  actionText: string
}

export interface UseCaseExtension {
  id?: number
  conditionText: string
  kind: 'ALTERNATE' | 'EXCEPTION'
  exit: 'RESUME' | 'END_SUCCESS' | 'END_FAILURE'
  steps: UseCaseExtensionStep[]
}

export interface UseCaseMainStep {
  id?: number
  actor: string
  actionText: string
  extensions: UseCaseExtension[]
}

export interface UseCaseLock {
  locked: boolean
  useCaseId: number
  lockedBy?: PeerEvaluationUserRef | null
  lockedAt?: string | null
  expiresAt?: string | null
  reason?: string | null
}

export interface UseCase {
  id?: number
  artifactKey?: string | null
  title: string
  description: string
  teamId: number
  // null on a new use case until the student picks one; the server refuses a save without it.
  primaryActorId: number | null
  secondaryActorIds?: number[]
  // The business rules that constrain this use case: CONSTRAINS links from each rule (BR-use-case-business-rules).
  // Required by the server; send [] for none.
  businessRuleIds: number[]
  trigger: string
  // Plain text, one line, at most 255 characters.
  frequencyOfUse?: string | null
  // Rich text: the HTML RichTextField produces.
  associatedInformation?: string | null
  assumptions?: string | null
  openIssues?: string | null
  preconditions?: Condition[]
  postconditions?: Condition[]
  mainSteps: UseCaseMainStep[]
  priority?: string | null
  notes?: string | null
  createdAt?: string | null
  updatedAt?: string | null
  createdBy?: PeerEvaluationUserRef | null
  updatedBy?: PeerEvaluationUserRef | null
  version?: number | null
  lock?: UseCaseLock | null
}

export interface UseCaseLockRequest {
  reason?: string
}

export interface UseCaseResponse extends ApiResult<UseCase> {}

export interface UseCaseLockResponse extends ApiResult<UseCaseLock> {}

export interface GlossaryTermResponse extends ApiResult<RequirementArtifact> {}
