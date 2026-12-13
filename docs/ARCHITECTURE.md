# MarketHub Architecture

## Runtime topology
React SPA → REST API (Spring Boot) → domain services → Spring Data JPA → MySQL.
The AI assistant calls a catalog-aware service; provider integration is optional and configured by environment variables.

## Backend modules
- `catalog`: product browse/search/details/admin management
- `cart`: cart read/add/update/remove
- `order`: checkout/order creation and customer order history
- `review`: product review endpoints
- `ai`: shopping assistant and product suggestions
- `security`: role model and request security
- `common`: API errors, validation and health endpoint

## Design decisions
A modular monolith is used initially. Domain boundaries keep future extraction possible without the operational overhead of microservices at the start. Money uses `BigDecimal`; API inputs use DTOs; persistence entities are not exposed directly.

## Important production work
Integrate a payment provider using signed webhooks and idempotency; implement full identity lifecycle and refresh-token rotation; add rate limiting, email delivery, audit trails, monitoring, backup/restore and security testing.
