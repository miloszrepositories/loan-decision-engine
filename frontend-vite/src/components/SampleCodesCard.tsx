const sampleCodes = [
  {
    personalCode: '49002010965',
    description: 'Debt scenario',
  },
  {
    personalCode: '49002010976',
    description: 'Segment 1, credit modifier 100',
  },
  {
    personalCode: '49002010987',
    description: 'Segment 2, credit modifier 300',
  },
  {
    personalCode: '49002010998',
    description: 'Segment 3, credit modifier 1000',
  },
]

export function SampleCodesCard() {
  return (
    <section className="panel sample-codes">
      <div className="panel__eyebrow">Mocked customer profiles</div>
      <h2>Example personal codes</h2>
      <ul className="sample-codes__list">
        {sampleCodes.map((sampleCode) => (
          <li key={sampleCode.personalCode}>
            <code>{sampleCode.personalCode}</code>
            <span className="sample-codes__description">{sampleCode.description}</span>
          </li>
        ))}
      </ul>
    </section>
  )
}
