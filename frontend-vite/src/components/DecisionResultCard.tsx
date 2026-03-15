import type { DecisionResponse } from '../types/decision'

type DecisionResultCardProps = {
  result: DecisionResponse
}

const reasonLabels: Record<DecisionResponse['reason'], string> = {
  APPROVED: 'Approved',
  CUSTOMER_HAS_DEBT: 'Customer has active debt',
  NO_SUITABLE_OFFER_FOUND: 'No suitable offer found',
}

export function DecisionResultCard({ result }: DecisionResultCardProps) {
  const isPositive = result.decision === 'POSITIVE'

  return (
    <section className={`panel result-card ${isPositive ? 'result-card--positive' : 'result-card--negative'}`}>
      <div className="panel__eyebrow">Decision result</div>
      <div className="result-card__headline">
        <h2>{isPositive ? 'Offer available' : 'Application declined'}</h2>
        <span className="decision-pill">{result.decision}</span>
      </div>
      <p className="result-card__reason">{reasonLabels[result.reason]}</p>

      {result.approvedAmount !== null && result.approvedPeriodMonths !== null ? (
        <dl className="result-grid">
          <div>
            <dt>Approved amount</dt>
            <dd>EUR {result.approvedAmount.toLocaleString()}</dd>
          </div>
          <div>
            <dt>Approved period</dt>
            <dd>{result.approvedPeriodMonths} months</dd>
          </div>
        </dl>
      ) : (
        <p className="result-card__note">
          No approvable combination was available under the current rules.
        </p>
      )}

      <p className="result-card__note">
        The approved offer can differ from the requested amount or period because
        the engine returns the maximum offer it can support.
      </p>
    </section>
  )
}
