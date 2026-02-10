# 🚀 Employee Management System

A RESTful web application built using **Spring Boot** that allows users to manage employee records (Create, Read, Update, Delete).

This project demonstrates backend development skills including REST API design, database integration, exception handling, and clean architecture.

---

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Postman (API Testing)

---

## 📌 Features

- ➕ Add new employee
- 📋 View all employees
- 🔍 Get employee by ID
- ✏️ Update employee details
- ❌ Delete employee
- ⚠️ Global exception handling
- 🗄 Database integration with MySQL

---

## 🏗 Project Structure

Employee-System
│── src/main/java
│ ├── controller
│ ├── service
│ ├── repository
│ ├── entity
│ └── exception
│
│── src/main/resources
│ └── application.properties
│
│── pom.xml
│── README.md


---

## ⚙️ Installation & Setup

### 1️⃣ Clone Repository

https://github.com/Pratik-Honmane/Employee-Management-System.git


### 2️⃣ Open in IntelliJ

- Open project as **Maven Project**
- Wait for dependencies to download

### 3️⃣ Configure Database

Update `application.properties`:

spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


Make sure MySQL server is running.

---

### 4️⃣ Run Application

Run:


Application will start at:

http://localhost:9006


---

## 🚀 Future Enhancements

- Add JWT Authentication
- Add Role-based Authorization
- Connect with React Frontend
- Deploy on AWS / Docker

---

## 👨‍💻 Author

**Pratik Mahaling Honmane**  
Full Stack Developer | DevOps Enthusiast  
📍 Maharashtra, India  
🔗 LinkedIn: https://www.linkedin.com/in/honmane-pratik



