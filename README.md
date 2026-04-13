# 🚀 Product Management API (Spring Boot)

## 📌 Overview
A **production-ready RESTful API** built using **Spring Boot** that performs **CRUD operations** on product data.

This project demonstrates:
- Clean **MVC architecture**
- Scalable backend design
- Industry-standard practices used in real-world applications

---

## 🧠 Problem Statement
Managing product data efficiently is a common backend requirement.  
This API provides a structured way to handle:
- Data persistence
- Business logic separation
- RESTful communication

---

## 🏗️ Architecture (MVC)

```
Client → Controller → Service → Repository → Database
```

### 🔹 Layers Explained:
- **Controller** → Handles HTTP requests/responses  
- **Service** → Contains business logic  
- **Repository** → Handles DB operations (Spring Data JPA)  
- **Model (Entity)** → Maps Java objects to DB tables  

---

## 🛠️ Tech Stack

| Technology | Purpose |
|----------|--------|
| Java | Core programming language |
| Spring Boot | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database interaction |
| MySQL | Relational database |
| Lombok | Reduces boilerplate code |
| Tomcat | Embedded server |
| Maven | Dependency management |

---

## ✨ Features

- ✅ Full CRUD Operations  
- ✅ RESTful API Design  
- ✅ Layered Architecture (MVC)  
- ✅ Exception Handling  
- ✅ MySQL Integration  
- ✅ Lombok Optimization  
- ✅ Scalable Code Structure  

---

## 🔗 API Endpoints

| Method | Endpoint | Description |
|--------|--------|------------|
| GET | `/products` | Fetch all products |
| GET | `/products/{id}` | Fetch product by ID |
| POST | `/products` | Create new product |
| PUT | `/products/{id}` | Update entire product |
| PATCH | `/products/{id}` | Partial update |
| DELETE | `/products/{id}` | Delete product |

---

## 📂 Project Structure

```
src/main/java
 ├── controller     → API endpoints
 ├── service        → Business logic
 ├── repository     → Database layer
 ├── model/entity   → Data models
 └── dto            → Data transfer objects
```

---

## ⚙️ Setup & Installation

### 🔹 1. Clone Repository
```bash
git clone https://github.com/your-username/product-management-api-springboot.git
cd product-management-api-springboot
```

### 🔹 2. Configure Database

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/product_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 🔹 3. Run Application
```bash
mvn spring-boot:run
```

📍 Server runs at:
```
http://localhost:8080
```

---

## 🧪 API Testing

Use:
- Postman  
- Thunder Client  
- Curl  

---

## 📸 Sample API Request

### 🔹 Create Product
```json
{
  "name": "Laptop",
  "price": 70000,
  "quantity": 10
}
```

---

## ⚡ Exception Handling
- Centralized exception handling implemented  
- Returns meaningful HTTP status codes  
- Improves API reliability  

---

## 🚀 Future Improvements

- 🔐 Authentication (JWT + Spring Security)  
- 📊 Swagger API Documentation  
- 🐳 Docker Containerization  
- ☁️ Cloud Deployment (AWS / GCP)  
- 📈 Pagination & Sorting  

---

## 📊 Why This Project Matters (For Recruiters)

✔ Demonstrates **backend fundamentals**  
✔ Shows understanding of **Spring ecosystem**  
✔ Follows **industry architecture (MVC)**  
✔ Clean and maintainable code structure  
✔ Ready for real-world scaling  

---

## 👨‍💻 Author
**Sohail Khan**
