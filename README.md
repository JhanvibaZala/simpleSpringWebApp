# 🛒 Simple Web App – CRUD Application - Day 4

This is a **Spring Boot based RESTful web application** that performs full **CRUD operations (Create, Read, Update, Delete)** on products.  
The backend is built using **Spring Boot + Spring Data JPA** and uses an **H2 in-memory database** for quick testing and development.  
All APIs were tested using **Postman**.

---

## 🚀 Features

- ✅ Create product records
- ✅ Retrieve all products or by ID
- ✅ Update existing product details
- ✅ Delete product entries
- ✅ REST API design using Spring MVC
- ✅ JPA integration for database operations
- ✅ In-memory **H2 Database**
- ✅ API testing via **Postman**

---

## 🧰 Tech Stack

- **Java 21**
- **Spring Boot 4**
- **Spring MVC**
- **Spring Data JPA**
- **H2 Database**
- **Maven**
- **Postman**

---

## 🔗 API Endpoints

| Method | Endpoint             | Description              |
|--------|----------------------|--------------------------|
| GET    | `/products`          | Get all products        |
| GET    | `/products/{id}`     | Get product by ID       |
| POST   | `/products`          | Add a new product       |
| PUT    | `/products`          | Update product details |
| DELETE | `/products/{id}`     | Delete a product by ID |

---

## 📬 Example Request – POST

**URL:**
```

[http://localhost:8080/products](http://localhost:8080/products)

````

**JSON Body:**
```json
{
  "prodId": 101,
  "prodName": "Laptop",
  "price": 55000
}
````

---

## 🛠️ How to Run the Project

### 1️⃣ Clone the repository

```bash
git clone <your-repository-link>
```

---

### 2️⃣ Open project in VS Code or IntelliJ

---

### 3️⃣ Install dependencies

```bash
./mvnw clean install
```

---

### 4️⃣ Run the application

```bash
./mvnw spring-boot:run
```

---

### 5️⃣ Use Postman to test APIs

Test all endpoints mentioned above using Postman.

---

## 🗄️ H2 Database Console

**URL:**

```
http://localhost:8080/h2-console
```

**Login details:**

| Field    | Value                |
| -------- | -------------------- |
| JDBC URL | `jdbc:h2:mem:testdb` |
| Username | `sa`                 |
| Password | *(empty)*            |

---

## ✅ Today's Progress

* Implemented full CRUD APIs
* Verified endpoints using Postman
* Connected application to H2 Database using JPA
* Validated data persistence

---

## 👩‍💻 Author

**Jhanvi Zala**
Information Technology Student
Backend Developer (Spring Boot & Java)

---

## ⭐ Future Improvements

* Add UI frontend (React)
* Add authentication (Spring Security)
* Switch database to MySQL
* Add pagination and search filters
* Improve exception handling

