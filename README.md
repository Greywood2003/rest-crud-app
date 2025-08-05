# REST CRUD App

This is a simple Java Spring Boot application that exposes a REST API for managing cloud vendor information. It performs basic **CRUD (Create, Read, Update, Delete)** operations using Spring Data JPA and a MySQL database.

---

## 🛠 Features

- Add a new cloud vendor
- Get details of a single vendor by ID
- Get a list of all cloud vendors
- Update vendor details
- Delete a vendor by ID

---

## 📦 Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

---

## 📁 Project Structure

```
com.greytech.rest_crud_app
│
├── controller          # REST endpoints
├── model               # Entity model
├── repository          # JPA repository interface
├── service             # Service interface
├── service.Impl        # Service implementation
└── RestCrudAppApplication.java  # Main Spring Boot application
```

---

## 🧪 API Endpoints

| Method | Endpoint               | Description              |
|--------|------------------------|--------------------------|
| GET    | `/cloudvendor`         | Get all vendors          |
| GET    | `/cloudvendor/{id}`    | Get vendor by ID         |
| POST   | `/cloudvendor`         | Create new vendor        |
| PUT    | `/cloudvendor`         | Update existing vendor   |
| DELETE | `/cloudvendor/{id}`    | Delete vendor by ID      |

---

## ⚙️ Configuration

Make sure your `application.properties` contains your DB settings:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cloud_vendor_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

---

## 🚀 Running the Application

### Using Maven:

```bash
mvn spring-boot:run
```

Make sure MySQL is running and the database `cloud_vendor_db` exists.

---

## 📬 Feedback or Contributions

Feel free to fork this repo, raise issues, or create pull requests!

---

## 📖 License

This project is open source and free to use.
