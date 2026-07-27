# 📝 To-Do List Application

A full-stack To-Do List application built using **Spring Boot**, **React**, and **MySQL**. It allows users to manage daily tasks by creating, updating, deleting, and marking them as completed.

## 🚀 Features

- ➕ Add new tasks
- ✏️ Update existing tasks
- ✅ Mark tasks as completed
- 📋 View all tasks
- 📂 View completed tasks
- ⏳ View pending tasks
- 🗑️ Delete tasks
- 🔄 RESTful API integration
- 🌐 React frontend with Spring Boot backend

---

## 🛠️ Tech Stack

### Backend
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

### Frontend
- React.js
- JavaScript
- HTML
- CSS
- Fetch API

### Database
- MySQL

---

## 📁 Project Structure

```
Backend/
 ├── Controller
 ├── Service
 ├── Repository
 ├── Entity
 ├── Configuration
 └── Resources

Frontend/
 ├── Components
 ├── Pages
 ├── CSS
 └── API Calls
```

---

## ⚙️ Backend Setup

### Clone the repository

```bash
git clone https://github.com/your-username/your-repository.git
```

### Configure MySQL

Create a database named:

```
finishers
```

Update `application.properties` with your MySQL username and password.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/finishers
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Run Backend

```bash
mvn spring-boot:run
```

Backend runs on

```
http://localhost:8484
```

---

## 💻 Frontend Setup

Install dependencies
```bash
npm install
```
Run React application

```bash
npm run dev
```
Frontend usually runs on
```
http://localhost:5173
```
---

## 📡 REST API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/addtask/{task}` | Add a new task |
| POST | `/updatetask/{id}/{task}` | Update task |
| POST | `/donetask/{id}` | Mark task as completed |
| POST | `/deletetask/{id}` | Delete task |
| GET | `/progress` | View all tasks |
| GET | `/completedtask` | View completed tasks |
| GET | `/NotCompletedTask` | View pending tasks |

---

## 🎯 Future Improvements

- User Authentication
- JWT Security
- Search Tasks
- Task Categories
- Due Dates
- Priority Levels
- Responsive UI
- Docker Deployment

---

## 👨‍💻 Author

**Prem Singh Shekhawat**

GitHub: https://github.com/your-username

LinkedIn: https://linkedin.com/in/your-profile

---

## ⭐ If you like this project

Please consider giving it a ⭐ on GitHub.
