# API overview

Base path: `/api/v1`

- `GET /products?q=&category=&page=&size=&sort=` — search catalog
- `GET /products/{id}` — product detail
- `GET /categories` — category list
- `GET /cart?sessionId=` — read cart
- `POST /cart/items` — add `{sessionId, productId, quantity}`
- `PATCH /cart/items/{itemId}` — update `{quantity}`
- `DELETE /cart/items/{itemId}?sessionId=` — remove item
- `POST /orders` — create `{sessionId, customerName, email, address}`
- `GET /orders?email=` — customer order history
- `POST /reviews` — create `{productId, author, rating, comment}`
- `POST /ai/chat` — assistant `{message}`
- `GET /admin/products` — admin product listing
- `POST /admin/products` — create product

Swagger UI: `/swagger-ui.html`
