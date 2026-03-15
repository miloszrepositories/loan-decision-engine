import type {
  ApiErrorResponse,
  DecisionRequest,
  DecisionResponse,
} from '../types/decision'

export class ApiError extends Error {
  public readonly status: number

  public readonly details: string[]

  constructor(message: string, status: number, details: string[]) {
    super(message)
    this.status = status
    this.details = details
  }
}

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? ''

export async function requestLoanDecision(
  request: DecisionRequest,
): Promise<DecisionResponse> {
  const response = await fetch(`${API_BASE_URL}/api/v1/loan-decisions`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(request),
  })

  if (!response.ok) {
    const errorBody = (await response.json()) as ApiErrorResponse
    throw new ApiError(errorBody.message, errorBody.status, errorBody.details)
  }

  return (await response.json()) as DecisionResponse
}
