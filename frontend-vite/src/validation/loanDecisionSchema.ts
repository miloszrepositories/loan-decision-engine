import { z } from 'zod'

export const loanDecisionSchema = z.object({
  personalCode: z
    .string()
    .min(1, 'Personal code is required')
    .regex(/^\d{11}$/, 'Personal code must contain exactly 11 digits'),
  loanAmount: z
    .number()
    .min(2000, 'Loan amount must be between 2000 and 10000')
    .max(10000, 'Loan amount must be between 2000 and 10000'),
  loanPeriodMonths: z
    .number()
    .min(12, 'Loan period must be between 12 and 60 months')
    .max(60, 'Loan period must be between 12 and 60 months'),
})

export type LoanDecisionFormValues = z.infer<typeof loanDecisionSchema>
