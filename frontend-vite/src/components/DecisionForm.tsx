import { zodResolver } from '@hookform/resolvers/zod'
import { useForm } from 'react-hook-form'
import { loanDecisionSchema, type LoanDecisionFormValues } from '../validation/loanDecisionSchema'

type DecisionFormProps = {
  isSubmitting: boolean
  onSubmit: (values: LoanDecisionFormValues) => void | Promise<void>
}

const fieldClassName = 'decision-form__field'

export function DecisionForm({ isSubmitting, onSubmit }: DecisionFormProps) {
  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<LoanDecisionFormValues>({
    resolver: zodResolver(loanDecisionSchema),
    defaultValues: {
      personalCode: '49002010987',
      loanAmount: 5000,
      loanPeriodMonths: 24,
    },
  })

  return (
    <form className="decision-form" onSubmit={handleSubmit(onSubmit)} noValidate>
      <div className={fieldClassName}>
        <label htmlFor="personalCode">Personal code</label>
        <input
          id="personalCode"
          type="text"
          inputMode="numeric"
          placeholder="49002010987"
          aria-invalid={Boolean(errors.personalCode)}
          {...register('personalCode')}
        />
        {errors.personalCode ? (
          <p className="field-error">{errors.personalCode.message}</p>
        ) : null}
      </div>

      <div className={fieldClassName}>
        <label htmlFor="loanAmount">Requested amount</label>
        <input
          id="loanAmount"
          type="number"
          min="2000"
          max="10000"
          step="100"
          aria-invalid={Boolean(errors.loanAmount)}
          {...register('loanAmount', { valueAsNumber: true })}
        />
        {errors.loanAmount ? (
          <p className="field-error">{errors.loanAmount.message}</p>
        ) : null}
      </div>

      <div className={fieldClassName}>
        <label htmlFor="loanPeriodMonths">Requested period in months</label>
        <input
          id="loanPeriodMonths"
          type="number"
          min="12"
          max="60"
          aria-invalid={Boolean(errors.loanPeriodMonths)}
          {...register('loanPeriodMonths', { valueAsNumber: true })}
        />
        {errors.loanPeriodMonths ? (
          <p className="field-error">{errors.loanPeriodMonths.message}</p>
        ) : null}
      </div>

      <button className="primary-button" type="submit" disabled={isSubmitting}>
        {isSubmitting ? 'Evaluating application...' : 'Get decision'}
      </button>
    </form>
  )
}
