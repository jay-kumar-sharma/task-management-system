# Task Management System

A full-stack Task Management System built using **Spring Boot**, **React.js**, **JWT Authentication**, **Spring Security**, and **MySQL**. The application provides secure user authentication, role-based authorization, and complete CRUD operations for managing tasks.

---

## 🚀 Features

### Backend

* User Registration
* User Login with JWT Authentication
* Password Encryption using BCrypt
* Role-Based Authorization (USER / ADMIN)
* CRUD Operations for Tasks
* Global Exception Handling
* Input Validation
* RESTful API Design
* Swagger API Documentation
* MySQL Database Integration

### Frontend

* User Registration
* User Login
* JWT Token Storage
* Protected Dashboard
* Create Task
* Update Task
* Delete Task
* View All Tasks
* Success & Error Messages
* Responsive User Interface

---

## 🛠 Tech Stack

### Backend

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* Hibernate
* JWT (JSON Web Token)
* MySQL
* Maven
* Swagger OpenAPI

### Frontend

* React.js
* React Router DOM
* Axios
* CSS

---

## 📁 Project Structure

### Backend

```
task-management-api
│
├── controller
├── service
├── repository
├── entity
├── dto
├── security
├── config
├── exception
└── util
```

### Frontend

```
task-management-ui
│
├── src
│   ├── api
│   ├── components
│   ├── context
│   ├── pages
│   ├── services
│   ├── App.jsx
│   └── main.jsx
```

---

## ⚙ Backend Setup

### Clone Repository

```bash
git clone <backend-repository-url>
```

### Configure Database

Create a MySQL database:

```sql
CREATE DATABASE task_management;
```

Update the database configuration inside:

```
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/task_management
spring.datasource.username=root
spring.datasource.password=your_password
```

### Run Backend

```bash
mvn clean install
mvn spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

---

## 💻 Frontend Setup

```bash
git clone <frontend-repository-url>
```

Install dependencies:

```bash
npm install
```

Run application:

```bash
npm run dev
```

Frontend runs on:

```
http://localhost:5173
```

---

## 🔐 Authentication

The application uses JWT Authentication.

After successful login, a JWT token is returned and stored in Local Storage.

Every protected API request includes:

```
Authorization: Bearer <JWT_TOKEN>
```

---

## 📚 API Endpoints

### Authentication

| Method | Endpoint              |
| ------ | --------------------- |
| POST   | /api/v1/auth/register |
| POST   | /api/v1/auth/login    |

### Tasks

| Method | Endpoint           |
| ------ | ------------------ |
| GET    | /api/v1/tasks      |
| POST   | /api/v1/tasks      |
| PUT    | /api/v1/tasks/{id} |
| DELETE | /api/v1/tasks/{id} |

---

## 📖 Swagger Documentation

Open:

```
http://localhost:8080/swagger-ui/index.html
```

---

## 🔒 Security

* JWT Authentication
* Spring Security
* BCrypt Password Encryption
* Role-Based Access Control
* CORS Configuration
* Input Validation

---

## 📸 Application Workflow

1. Register a new user
2. Login using email and password
3. Receive JWT Token
4. Access the protected dashboard
5. Create new tasks
6. Update existing tasks
7. Delete completed tasks

---

## 📌 Future Improvements

* Refresh Token Support
* Docker Deployment
* Redis Caching
* Email Verification
* Task Search & Filtering
* Pagination & Sorting
* User Profile Management
* File Upload Support
* Unit & Integration Testing
* CI/CD Pipeline

---

## 👨‍💻 Author

**Jay Kumar Sharma**

Backend Developer (Java | Spring Boot)

---

## 📄 License

This project is created for learning and internship assessment purposes.
