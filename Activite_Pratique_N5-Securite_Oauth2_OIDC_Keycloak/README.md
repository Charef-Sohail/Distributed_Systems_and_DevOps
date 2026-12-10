# E-commerce OAuth2/OIDC with Keycloak

This project demonstrates a small e-commerce application with an Angular client and two Spring Boot services secured with Keycloak-issued JWTs.

## Project structure

| Component | Purpose | Local address |
| --- | --- | --- |
| `inventory-service` | Product API, H2 database, and JWT resource server | `http://localhost:8087` |
| `order-service` | Order API; retrieves product details from the inventory service | `http://localhost:8088` |
| `ecom-app-angular` | Angular storefront, Keycloak login, and role-based route guards | `http://localhost:4200` |

Both backend services use in-memory H2 databases. The inventory service seeds products at startup; the order service seeds sample orders and order items.

## Prerequisites

- Java 21
- Node.js and npm compatible with the Angular project
- A Keycloak server available at `http://localhost:8080`
- A Keycloak realm named `bdcc-realm` and client named `ecom-client-ang`

Configure the Keycloak client for the Angular app's local origin (`http://localhost:4200`) and add the `USER` and `ADMIN` realm roles to the appropriate users. The Angular routes require `ADMIN` for products and `USER` for customers and orders.

## Run locally

Start each component in a separate terminal. Start Keycloak first, then the inventory service before the order service.

### Inventory service

```powershell
cd inventory-service
.\mvnw.cmd spring-boot:run
```

### Order service

```powershell
cd order-service
.\mvnw.cmd spring-boot:run
```

### Angular application

```powershell
cd ecom-app-angular
npm ci
npm start
```

Open `http://localhost:4200`. The app uses Keycloak's `check-sso` flow and redirects to Keycloak when a protected route requires login.

## Useful endpoints

- Inventory: `GET http://localhost:8087/api/products` and `GET http://localhost:8087/api/products/{id}`
- Orders: `GET http://localhost:8088/api/orders` and `GET http://localhost:8088/api/orders/{id}`
- H2 consoles: `http://localhost:8087/h2-console` and `http://localhost:8088/h2-console`
- Swagger UI (where enabled): `http://localhost:8087/swagger-ui/index.html` and `http://localhost:8088/swagger-ui/index.html`

The backend JWT converters map Keycloak realm roles into Spring Security authorities. Check each service's `SecurityConfig` for the effective API authorization rules; Angular route guards alone do not secure an API.

## Tests

Run backend tests from either service directory:

```powershell
.\mvnw.cmd test
```

Run Angular tests from `ecom-app-angular`:

```powershell
npm test
```