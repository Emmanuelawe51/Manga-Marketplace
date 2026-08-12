# Manga Marketplace

A full-stack manga marketplace built with Spring Boot, Thymeleaf, JavaScript, JPA, and H2. The application demonstrates a product catalogue, basic session-based customer authentication, shopping cart management, checkout, and order history.

![Manga Marketplace product catalogue](docs/products.png)

## Features

- Browse a catalogue of manga volumes and view product details
- Create an account and sign in with an HTTP session
- Add products to an in-memory cart and adjust quantities
- Complete a demo checkout and view order history
- Persist customers, products, and orders with Spring Data JPA and H2
- Run locally with Maven or Docker Compose

## Tech stack

- Java 17
- Spring Boot 3.5
- Spring MVC and Thymeleaf
- Spring Data JPA
- Spring Session JDBC
- H2 Database
- HTML, CSS, and JavaScript
- Maven and Docker

## Screenshots and demo

| Product catalogue | Shopping cart |
| --- | --- |
| ![Product catalogue](docs/products.png) | ![Shopping cart](docs/Cart.png) |

| Login | Setup |
| --- | --- |
| ![Login page](docs/login.png) | ![Project setup](docs/setup.png) |

- [Watch the demo](docs/demo.mp4)
- [View the project report](docs/project-report.html)

## Run locally

### Prerequisites

- Java 17 or later

### Maven wrapper

```bash
./mvnw spring-boot:run
```

Then open [http://localhost:8080/products](http://localhost:8080/products).

On Windows, use `mvnw.cmd spring-boot:run`.

### Docker Compose

```bash
docker compose up --build
```

Then open [http://localhost:8080/products](http://localhost:8080/products).

## Tests

```bash
./mvnw test
```

## Data

The application uses a file-backed H2 database under `data/`. This directory is created locally and excluded from version control. Sample manga products are inserted when the application starts.

## Current limitations

This project was created as a university demonstration and intentionally uses a simplified domain model:

- Passwords are stored as plain text. The account flow demonstrates session handling, not production-grade authentication security.
- The cart is held by a singleton service, so one application-wide in-memory cart is shared across sessions.
- Cart quantities are stored on the `Product` entity rather than a separate `CartItem` entity.
- The search control is visual only and is not connected to a search endpoint.

For a production application, these areas should be replaced with password hashing and Spring Security, per-user carts, a dedicated cart-item model, validation, and broader automated test coverage.
