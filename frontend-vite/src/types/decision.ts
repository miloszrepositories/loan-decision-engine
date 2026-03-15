export type Decision = 'POSITIVE' | 'NEGATIVE'

export type DecisionReason =
  | 'APPROVED'
  | 'CUSTOMER_HAS_DEBT'
  | 'NO_SUITABLE_OFFER_FOUND'

export type DecisionRequest = {
  personalCode: string
  loanAmount: number
  loanPeriodMonths: number
}

export type DecisionResponse = {
  decision: Decision
  approvedAmount: number | null
  approvedPeriodMonths: number | null
  reason: DecisionReason
}

export type ApiErrorResponse = {
  timestamp: string
  status: number
  error: string
  message: string
  details: string[]
}
