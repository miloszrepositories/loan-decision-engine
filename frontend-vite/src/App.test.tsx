import { render } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import App from './App'

const originalFetch = globalThis.fetch

describe('App', () => {
  beforeEach(() => {
    globalThis.fetch = vi.fn()
  })

  afterEach(() => {
    vi.restoreAllMocks()
  })

  afterAll(() => {
    globalThis.fetch = originalFetch
  })

  it('renders the form and sample codes', () => {
    const view = render(<App />)

    expect(view.getByLabelText(/personal code/i)).toBeInTheDocument()
    expect(view.getByLabelText(/requested amount/i)).toBeInTheDocument()
    expect(view.getByLabelText(/requested period in months/i)).toBeInTheDocument()
    expect(view.getByText('49002010998')).toBeInTheDocument()
  })

  it('shows validation errors', async () => {
    const user = userEvent.setup()
    const view = render(<App />)

    await user.clear(view.getByLabelText(/personal code/i))
    await user.clear(view.getByLabelText(/requested amount/i))
    await user.type(view.getByLabelText(/requested amount/i), '1000')
    await user.clear(view.getByLabelText(/requested period in months/i))
    await user.type(view.getByLabelText(/requested period in months/i), '10')
    await user.click(view.getByRole('button', { name: /get decision/i }))

    expect(await view.findByText(/personal code is required/i)).toBeInTheDocument()
    expect(view.getByText(/loan amount must be between 2000 and 10000/i)).toBeInTheDocument()
    expect(view.getByText(/loan period must be between 12 and 60 months/i)).toBeInTheDocument()
  })

  it('renders a positive decision after successful submission', async () => {
    const user = userEvent.setup()
    vi.mocked(globalThis.fetch).mockResolvedValue(
      new Response(
        JSON.stringify({
          decision: 'POSITIVE',
          approvedAmount: 3600,
          approvedPeriodMonths: 12,
          reason: 'APPROVED',
        }),
        { status: 200, headers: { 'Content-Type': 'application/json' } },
      ),
    )

    const view = render(<App />)
    await user.click(view.getByRole('button', { name: /get decision/i }))

    expect(await view.findByText(/offer available/i)).toBeInTheDocument()
    expect(view.getByText(/eur 3,600/i)).toBeInTheDocument()
    expect(view.getByText(/12 months/i)).toBeInTheDocument()
  })

  it('renders a negative decision response', async () => {
    const user = userEvent.setup()
    vi.mocked(globalThis.fetch).mockResolvedValue(
      new Response(
        JSON.stringify({
          decision: 'NEGATIVE',
          approvedAmount: null,
          approvedPeriodMonths: null,
          reason: 'CUSTOMER_HAS_DEBT',
        }),
        { status: 200, headers: { 'Content-Type': 'application/json' } },
      ),
    )

    const view = render(<App />)
    await user.click(view.getByRole('button', { name: /get decision/i }))

    expect(await view.findByText(/application declined/i)).toBeInTheDocument()
    expect(view.getByText(/customer has active debt/i)).toBeInTheDocument()
  })

  it('renders backend errors', async () => {
    const user = userEvent.setup()
    vi.mocked(globalThis.fetch).mockResolvedValue(
      new Response(
        JSON.stringify({
          timestamp: '2026-03-15T12:00:00Z',
          status: 404,
          error: 'Not Found',
          message: 'Customer profile not found',
          details: ['Customer profile not found for personal code: 49002010000'],
        }),
        { status: 404, headers: { 'Content-Type': 'application/json' } },
      ),
    )

    const view = render(<App />)
    await user.clear(view.getByLabelText(/personal code/i))
    await user.type(view.getByLabelText(/personal code/i), '49002010000')
    await user.click(view.getByRole('button', { name: /get decision/i }))

    expect(await view.findByText(/request failed/i)).toBeInTheDocument()
    expect(
      view.getByText('Customer profile not found for personal code: 49002010000'),
    ).toBeInTheDocument()
  })
})
