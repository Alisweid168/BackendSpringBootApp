# 📘 Sales System API

### 🖥️ Access:

* App: `http://localhost:8081`
* H2 Console: `http://localhost:8081/h2-console`

---

## 🔹 API Endpoints

## 📦 Products

* `GET /api/products` – Get all products
* `GET /api/products/{id}` – Get product by ID
* `POST /api/products` – Create product
* `PUT /api/products/{id}` – Update product
* `DELETE /api/products/{id}` – Delete product

## 📦 Sample Requests

### ➕ Create Product
**POST** `/api/products`
```json

{
  "name": "Smartphone",
  "description": "Latest smartphone model",
  "category": "Electronics",
  "price": 699.99
}
```
### ✏️ Update Product

**PUT** `/api/products/{id}`

```json
{
  "name": "Smartphone X",
  "description": "Updated model with AI features",
  "category": "Electronics",
  "price": 799.99
}
```
---

## 👤 Clients

* `GET /api/clients` – Get all clients
* `GET /api/clients/{id}` – Get client by ID
* `POST /api/clients` – Create client
* `PUT /api/clients/{id}` – Update client
* `Delete /api/clients/{id}` – Delete client
### ➕ Create Client

**POST** `/api/clients`

```json
{
  "name": "Alice",
  "lastName": "Wilson",
  "mobile": "444-555-6666"
}
```

### ✏️ Update Client

**PUT** `/api/clients/{id}`

```json
{
  "name": "Alice",
  "lastName": "Johnson",
  "mobile": "999-888-7777"
}
```

---

## 💰 Sales

* `GET /api/sales` – Get all sales
* `GET /api/sales/{id}` – Get sale by ID
* `POST /api/sales` – Create sale
* `DELETE /api/sales` – Delete sale
* `PUT /api/sales/transactions/{transactionId}` – Update transaction
* 




### ➕ Create Sale with Transactions

**POST** `/api/sales`

```json
{
  "clientId": 1,
  "seller": "Sales Representative",
  "transactions": [
    {
      "productId": 1,
      "quantity": 2,
      "price": 999.99
    },
    {
      "productId": 2,
      "quantity": 1,
      "price": 29.99
    }
  ]
}
```

### ✏️ Update Sale Transaction

**PUT** `/api/sales/transactions/{transactionId}`

```json
{
  "quantity": 3,
  "price": 899.99
}
```

---

## 📋 Features

* Manage Products, Clients, and Sales
* Add, edit, and delete sale transactions
* All transaction updates are logged:

    * Tracked in `audit_logs` table with old/new values and timestamps
    * Also printed to the console

---

## 📚 API Documentation (Swagger UI)

The project includes **Swagger UI** for interactive API exploration and testing.

### 🔗 Access Swagger

After starting the application, visit:

```
http://localhost:8081/swagger-ui/index.html
```

### 🧰 Features of Swagger UI

* View all available endpoints grouped by controller
* Test requests directly from the browser
* View request/response formats
* Validate inputs interactively

### ⚙️ Technologies Used

* Springdoc OpenAPI 3 (via `springdoc-openapi-ui` dependency)

---



