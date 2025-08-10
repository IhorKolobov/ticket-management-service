# 🎫 Ticketing System — Backend Home Assignment

This is a backend project for a simplified support ticketing system built with **Java + Spring Boot**.  
The focus is on **secure API design**, **JWE-based authentication**, **ownership-based access control**, and *
*role-based filtering**.

---

## 📦 Tech Stack

- Java 17
- Spring Boot
- Spring Security
- Gradle
- Nimbus JOSE + JWT (for JWE support)
- Lombok
- Jakarta Validation (for input data)

---

## 🔐 Authentication

Authentication is implemented using **JWE (JSON Web Encryption)**.  
When a user logs in, a JWE token is issued with the following claims:

```json
{
  "userId": "<UUID>",
  "role": "<USER | AGENT>"
}
```

This token must be passed in the `Authorization` header (as a **Bearer token**) for all protected endpoints.

---

## 👤 Mock Users

The user base is hardcoded for simplicity.  
Below are the available users:

| Username | Password  | Role  | UUID                                   |
|----------|-----------|-------|----------------------------------------|
| john     | pass123   | USER  | `11111111-1111-1111-1111-111111111111` |
| agent1   | agentpass | AGENT | `22222222-2222-2222-2222-222222222222` |

---

## 📥 Setup Instructions

1. Open the project in your preferred **IDE (e.g., IntelliJ IDEA)**.

2. Build and run using Gradle:

```
./gradlew bootRun
```

---

## ✅ Features Implemented

- [x] **Login** with mock users and generation of JWE token
- [x] **Token validation** using custom `OncePerRequestFilter`
- [x] **Ticket creation** (by authenticated users only)
- [x] **Ownership filtering**:
    - Users see only their own tickets
    - Agents see only tickets assigned to them
- [x] **Input validation** using `@Valid` and `Jakarta Validation API`
- [x] **Strategy Pattern** to handle multiple user roles

---

## 🧪 How to Test

Use Postman or curl to test the following scenarios:

### 1. Login as user

**POST** `http://localhost:8080/auth/login`  
Body:

```json
{
  "username": "john",
  "password": "pass123"
}
```

Response: User's JWE token

---

### 2. Create Ticket and assign it to agent with specific assigneeId

**POST** `http://localhost:8080/tickets`  
Header: `Authorization: Bearer <token>`  
Body:

```json
{
  "subject": "Payment issue",
  "description": "Was charged twice.",
  "assigneeId": "22222222-2222-2222-2222-222222222222"
}
```

---

### 3. List Tickets

**GET** `http://localhost:8080/tickets`  
Header: `Authorization: Bearer <token>`

- Users see tickets they created

---

### 4. Login as agent

**POST** `http://localhost:8080/auth/login`  
Body:

```json
{
  "username": "agent1",
  "password": "agentpass"
}
```

Response: Agent's JWE token

---

### 3. List Tickets assigned to agent

**GET** `http://localhost:8080/tickets`  
Header: `Authorization: Bearer <token>`

- Agent see tickets assigned to him

---

## ⚠️ Notes

- All UUID fields are validated using a strict regex pattern
- AssigneeId must be a **valid UUID**
- The project uses in-memory storage (no database)