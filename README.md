# Spring Boot REST API & Hibernate / JPA Persistence (Task 4)

A Java 17 REST API for managing customers and purchase orders. It uses Spring Boot, Spring Data JPA, Hibernate, MySQL, and Jakarta Bean Validation.

## Task requirements covered

- JPA entities: `Customer` and `PurchaseOrder`, mapped to `customers` and `purchase_orders`.
- Relationship mapping: `Customer` has `@OneToMany` orders; `PurchaseOrder` has `@ManyToOne` customer.
- Repositories: Spring Data `JpaRepository` interfaces with custom JPQL `@Query` methods.
- Service layer: create, read, update, and delete operations with not-found and duplicate checks.
- REST controllers: GET, POST, PUT, DELETE endpoints for customers and orders.
- Request validation: `@NotNull`, `@NotBlank`, `@Size`, `@Email`, `@Min`, and `@DecimalMin`.
- Centralized validation and API exception responses.

## Requirements

- JDK 17 or later
- Maven 3.9+ (or use `mvnw.cmd` on Windows)
- MySQL Server 8+

## Configure MySQL

1. Start MySQL Server.
2. Open MySQL Workbench or the MySQL command line and run:

```sql
CREATE DATABASE cogniva_task4;
```

3. In the VS Code PowerShell terminal, set the password for the current terminal session (replace the example with your MySQL root password):

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

The database URL and username are configured in `src/main/resources/application.properties`. The password is read from the `DB_PASSWORD` environment variable and is not stored in this repository.

## Build and test

Run these commands from the folder that contains `pom.xml`:

```powershell
mvn clean test
```

If Maven is not installed globally, use:

```powershell
.\mvnw.cmd clean test
```

The automated context test uses an in-memory H2 database, so MySQL does not need to be running for the test command.

## Run the API

Make sure MySQL is running, the database exists, and `DB_PASSWORD` is set in the same terminal. Then run:

```powershell
mvn spring-boot:run
```

Or:

```powershell
.\mvnw.cmd spring-boot:run
```

The API starts at `http://localhost:8080`.

## API endpoints

### Customers — `/api/customers`

| Method | Path | Purpose |
|---|---|---|
| GET | `/api/customers` | List all customers |
| GET | `/api/customers/{id}` | Get one customer |
| POST | `/api/customers` | Create a customer |
| PUT | `/api/customers/{id}` | Update a customer |
| DELETE | `/api/customers/{id}` | Delete a customer |

Example customer request:

```json
{
  "name": "Riya Kumar",
  "email": "riya@example.com"
}
```

### Orders — `/api/orders`

| Method | Path | Purpose |
|---|---|---|
| GET | `/api/orders` | List all orders |
| GET | `/api/orders/{id}` | Get one order |
| GET | `/api/orders?customerId=1` | List orders for one customer |
| POST | `/api/orders` | Create an order |
| PUT | `/api/orders/{id}` | Update an order |
| DELETE | `/api/orders/{id}` | Delete an order |

Example order request (create the customer first):

```json
{
  "productName": "Keyboard",
  "quantity": 2,
  "amount": 1499.00,
  "customerId": 1
}
```

## Example response and status codes

- Successful create: HTTP `201 Created`.
- Successful delete: HTTP `204 No Content`.
- Invalid request: HTTP `400 Bad Request` with field-level validation messages.
- Missing customer/order: HTTP `404 Not Found`.
- Duplicate customer email or database conflict: HTTP `409 Conflict`.

## Push to GitHub

Create an empty **public** repository on GitHub (do not add a README, .gitignore, or license because this project already contains files). Then run these commands from this project folder, replacing the URL with your own repository URL:

```powershell
git init
git add .
git commit -m "Complete Spring Boot REST API Task 4"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/spring-boot-rest-api-task4.git
git push -u origin main
```

After the push succeeds, submit the public repository URL in the internship portal.
