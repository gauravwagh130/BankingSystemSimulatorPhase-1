# 🏦 Banking System Simulator

**Mini Project – Backend Development (Phase 1)**

---

## 📖 Project Overview

The **Banking System Simulator** is a **Spring Boot–based monolithic backend application** that simulates real-world banking operations such as **account creation, deposits, withdrawals, fund transfers, and transaction history retrieval**.

This project is an enhancement of the **Core Java Banking System (Mini Project 1)**, migrated to a **Spring Boot Monolithic Architecture** with **MongoDB** as the persistence layer and **RESTful APIs** for interaction.

---

## 🛠️ Tech Stack

| Component   | Technology          |
| ----------- | ------------------- |
| Backend     | Spring Boot         |
| Database    | MongoDB             |
| Build Tool  | Maven               |
| ORM         | Spring Data MongoDB |
| Testing     | JUnit 5, Mockito    |
| API Testing | Postman             |

---

## 🏗 Application Architecture

```
Controller → Service → Repository → MongoDB
```

```
com.bankingsystem
├── controller      # REST Controllers
├── service         # Business Logic
├── repository      # MongoDB Repositories
├── model           # Entities & DTOs
├── exception       # Custom Exceptions & Global Handler
└── config          # Configuration Classes
```

---

## ⚙️ Core Functionalities

### 1️⃣ Account Management

- Auto-generated account number (Initials + random 4 digits)
- Initial balance = 0
- Account status (ACTIVE / INACTIVE)
- Account creation timestamp

### MongoDB Collection: `accounts`

```json
{
  "_id": "674ff37dca123e48f9b2d5ab",
  "accountNumber": "JOH2871",
  "holderName": "John Doe",
  "balance": 12000.5,
  "status": "ACTIVE",
  "createdAt": "2025-11-07T09:30:00Z"
}
```

---

### 2️⃣ Transactions

- Deposit
- Withdraw
- Transfer

### MongoDB Collection: `transactions`

```json
{
  "_id": "674ff3aeca123e48f9b2d5ac",
  "transactionId": "TXN-20251107-001",
  "type": "TRANSFER",
  "amount": 500.0,
  "timestamp": "2025-11-07T09:32:10Z",
  "status": "SUCCESS",
  "sourceAccount": "JOH2871",
  "destinationAccount": "ANN9810"
}
```

---

## 🔗 REST API Endpoints

### Create Account

**POST** `/api/accounts`

```json
{
  "holderName": "John Doe"
}
```

### Get All Accounts

**GET** `/api/accounts`

### Get Account by Number

**GET** `/api/accounts/{accountNumber}`

### Deposit Money

**PUT** `/api/accounts/{accountNumber}/deposit`

```json
{
  "amount": 500
}
```

### Withdraw Money

**PUT** `/api/accounts/{accountNumber}/withdraw`

```json
{
  "amount": 200
}
```

### Transfer Money

**POST** `/api/accounts/transfer`

```json
{
  "sourceAccount": "JOH2871",
  "destinationAccount": "ANN9810",
  "amount": 300
}
```

### Get Transactions

**GET** `/api/accounts/{accountNumber}/transactions`

---

## ❌ Error Handling

- Custom business exceptions
- Global exception handling using `@ControllerAdvice`
- Standard error response structure

### Sample Error Response

```json
{
  "statusCode": 400,
  "timestamp": "2025-11-07T10:15:00",
  "message": "Validation failed",
  "description": "Amount must be greater than zero"
}
```

---

## 🧪 Testing

- Unit testing with **JUnit 5** and **Mockito**
- Service-layer logic fully covered
- API testing using **Postman**

---

## ▶️ Setup & Run

### Prerequisites

- Java 17+
- Maven
- MongoDB

### application.properties

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/bankingsystem
spring.data.mongodb.database=bankingsystem
server.port=8080
```

### Run Application

```bash
mvn spring-boot:run
```

### Access URL

```
http://localhost:8080
```

---

## ✨ Features Implemented

✔ Account creation & retrieval  
✔ Deposit, withdraw & transfer  
✔ MongoDB persistence  
✔ Validation & global exception handling  
✔ Logging  
✔ Unit testing

---

## 🎯 Conclusion

This project fulfills all requirements for **Mini Project – Backend Development (Phase 1)** and demonstrates a **clean, scalable Spring Boot monolithic backend** with MongoDB.
