import { useState } from 'react'
import { requestLoanDecision, ApiError } from './api/loanDecisionApi'
import { DecisionForm } from './components/DecisionForm'
import { DecisionResultCard } from './components/DecisionResultCard'
import { SampleCodesCard } from './components/SampleCodesCard'
import type { DecisionResponse } from './types/decision'
import type { LoanDecisionFormValues } from './validation/loanDecisionSchema'
import './App.css'

function App() {
  const [result, setResult] = useState<DecisionResponse | null>(null)
  const [errorMessage, setErrorMessage] = useState<string | null>(null)
  const [errorDetails, setErrorDetails] = useState<string[]>([])
  const [isSubmitting, setIsSubmitting] = useState(false)

  async function handleSubmit(values: LoanDecisionFormValues) {
    setIsSubmitting(true)
    setErrorMessage(null)
    setErrorDetails([])

    try {
      const decision = await requestLoanDecision(values)
      setResult(decision)
    } catch (error) {
      setResult(null)
      if (error instanceof ApiError) {
        setErrorMessage(error.message)
        setErrorDetails(error.details)
      } else {
        setErrorMessage('Unable to reach the decision service.')
        setErrorDetails(['Check whether the backend is running on the configured API URL.'])
      }
    } finally {
      setIsSubmitting(false)
    }
  }

  return (
    <main className="app-shell">
      <section className="dashboard">
        <div className="dashboard__main">
          <section className="hero-panel">
            <div className="hero-panel__copy">
              <p className="hero-panel__eyebrow">Loan decision engine</p>
              <h1>Selected-period-first loan decisions in one view.</h1>
              <p className="hero-panel__body">
                Submit a personal code, requested amount, and requested period.
                The engine calculate the chosen period first and falls back to
                alternative periods only when criteria of acceptances are approve.
              </p>
            </div>
          </section>

          <section className="dashboard__bottom-row">
            <SampleCodesCard />

            {errorMessage ? (
              <section className="panel result-card error-card" role="alert">
                <div className="panel__eyebrow">Decision result</div>
                <h2>Request failed</h2>
                {errorDetails.length > 0 ? (
                  <ul className="error-card__list">
                    {[...new Set(errorDetails)].map((detail) => (
                      <li key={detail}>{detail}</li>
                    ))}
                  </ul>
                ) : (
                  <p>{errorMessage}</p>
                )}
              </section>
            ) : result ? (
              <DecisionResultCard result={result} />
            ) : (
              <section className="panel result-card result-card--placeholder">
                <div className="panel__eyebrow">Decision result</div>
                <h2>Awaiting evaluation</h2>
                <p className="result-card__note">
                  Submit the form to see the approved amount, approved period, or
                  the rejection reason.
                </p>
              </section>
            )}
          </section>
        </div>

        <div className="dashboard__sidebar">
          <section className="panel panel--form">
            <div className="panel__eyebrow">Decision request</div>
            <DecisionForm isSubmitting={isSubmitting} onSubmit={handleSubmit} />
          </section>
        </div>
      </section>
    </main>
  )
}

export default App
