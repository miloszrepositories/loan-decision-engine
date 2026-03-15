# Loan Decision Engine

Production-style take-home solution for a banking-style loan decision system. The project contains a Spring Boot backend, a React frontend, backend and frontend tests, and Docker support for running the full stack locally.

## Project Overview

The application accepts a personal code, requested loan amount, and requested loan period in months. It returns a loan decision plus the best offer the engine can provide under the assignment rules.

The implementation follows the required interpretation:

- The engine first calculates the maximum approvable amount for the selected period.
- Only if the selected period cannot produce a valid offer does it search alternative periods.
- Alternative offers are ranked by highest approved amount, then shortest period.
- The requested amount is part of the API input and validation, but the returned amount is the maximum amount the backend can approve under the selected strategy.

## Tech Stack

- Backend: Java 21, Spring Boot 3, Maven
- Frontend: React 19, TypeScript, Vite
- Testing: JUnit 5, AssertJ, Spring Boot MockMvc, Vitest, React Testing Library
- Containers: Docker, Docker Compose

## Business Rules

- `49002010965` -> customer has debt
- `49002010976` -> active customer, credit modifier `100`
- `49002010987` -> active customer, credit modifier `300`
- `49002010998` -> active customer, credit modifier `1000`
- Minimum loan amount: `2000`
- Maximum loan amount: `10000`
- Minimum loan period: `12`
- Maximum loan period: `60`
- Credit score formula: `(creditModifier / loanAmount) * loanPeriodMonths`
- If credit score is below `1`, the loan is rejected for that amount and period
- If credit score is at least `1`, the loan is approvable
- Customers with debt always receive a negative decision

## Decision Strategy

1. Validate the request.
2. Load the mocked customer profile from the provider abstraction.
3. If the customer has debt, return `NEGATIVE`.
4. For the selected period, calculate the maximum approvable amount as `min(10000, creditModifier * loanPeriodMonths)`.
5. If that calculated amount is below `2000`, the selected period has no valid offer.
6. If the calculated amount is at least `2000`, verify that it still satisfies the score rule `(creditModifier / approvedAmount) * loanPeriodMonths >= 1`.
7. If the selected period yields a valid offer, return it immediately and stop. The backend does not continue searching for a larger offer in other periods.
8. If the selected period does not yield a valid offer, search periods `12..60` and select the best alternative offer by:
   - highest approved amount
   - shortest period when approved amounts are equal
9. If no valid offer exists in any period, return `NEGATIVE`.

### Practical Interpretation

This backend intentionally uses a selected-period-first rule.

That means the same customer can receive different results depending on the requested period:

- `49002010976` with `24` months returns `2400` for `24` months.
  Why: `100 * 24 = 2400`, so the selected period already has a valid offer and the backend stops there.
- `49002010976` with `12` months returns `6000` for `60` months.
  Why: `100 * 12 = 1200`, which is below the minimum allowed amount `2000`, so the selected period has no valid offer and only then the backend searches alternative periods.
- `49002010987` with a request of `9000` for `60` months returns `10000` for `60` months.
  Why: the backend returns the maximum approvable amount for the selected valid period, not the requested amount, and the result is capped by the assignment maximum of `10000`.

This is different from a global-best-offer strategy. The backend does not always search every period first. It prioritizes the user-selected period and treats other periods as fallback only.

## API Contract

Endpoint:

```text
POST /api/v1/loan-decisions
```

Request:

```json
{
  "personalCode": "49002010987",
  "loanAmount": 5000,
  "loanPeriodMonths": 12
}
```

Response:

```json
{
  "decision": "POSITIVE",
  "approvedAmount": 3600,
  "approvedPeriodMonths": 12,
  "reason": "APPROVED"
}
```

Validation rules:

- `personalCode` is required and must contain exactly `11` digits
- `loanAmount` must be between `2000` and `10000`
- `loanPeriodMonths` must be between `12` and `60`

Error handling:

- `400` for validation errors
- `404` for unknown personal codes
- Structured error response with timestamp, status, error, message, and details

## How To Run Locally

Backend:

```bash
cd backend-spring
./mvnw spring-boot:run
```

Frontend:

```bash
cd frontend-vite
npm install
npm run dev
```

## How To Run With Docker

```bash
docker compose up --build
```

Services:

- Frontend (docker) : `http://localhost:80` ; Frontend (dev) : http://localhost:5173
- Backend API: `http://localhost:8080/api/v1/loan-decisions`

The frontend container serves the built application through Nginx and proxies `/api` to the backend container.

## Testing

Backend:

```bash
cd backend-spring
./mvnw test
```

Frontend:

```bash
cd frontend-vite
npm install
npm run test
```

## Example Personal Codes

- `49002010965` -> debt
- `49002010976` -> segment 1, credit modifier `100`
- `49002010987` -> segment 2, credit modifier `300`
- `49002010998` -> segment 3, credit modifier `1000`

## Assumptions And Interpretation Notes

- The approved amount is driven by the assignment rule to return the maximum approvable amount, not the requested amount.
- The request amount is still accepted and validated because it is part of the required API contract.
- For a valid selected period, the backend does not search other periods even when another period could yield a larger offer.
- The maximum approved amount for a given period is derived from the assignment formula and constraints, which in this implementation results in `min(10000, creditModifier * period)`.
- The mocked customer profile provider stands in for an external registry integration.

## Improvement Suggestions

- The assignment should clarify the offer selection strategy when multiple valid amount and period combinations exist, and it should include explicit acceptance examples for those combinations.
- It would also help to define the expected product behavior in more human terms. A reader can reasonably assume that "return the maximum sum" means "always return the globally best offer", while another reader can reasonably interpret it as "respect the selected period first and only search alternatives as fallback". Both are defensible, so the assignment should state which decision strategy is expected.

## Potential New Features

- Add alternative offer selection strategies alongside the current selected-period-first strategy. For example, the project could support a global-best-offer strategy, shortest-period-first strategy, or strategy selection based on product rules or configuration.
- Replace mocked customer data with real external data sources. The current provider abstraction already makes it possible to swap hardcoded profiles for registry, credit bureau, or internal customer-profile integrations without changing the controller or core decision flow.

## 👤 Maintainer

**Milosz Podsiadly**  
📧 [m.podsiadly99@gmail.com](mailto:m.podsiadly99@gmail.com)  
🔗 [GitHub – MiloszPodsiadly](https://github.com/MiloszPodsiadly)

---

## 🪪 License

Licensed under the [MIT License](https://opensource.org/licenses/MIT).