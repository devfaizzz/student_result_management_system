# 🎓 Student Result Management System

A full-stack CRUD web application for managing student records and their exam results, built with **Java**, **Spring Boot MVC**, **Hibernate ORM**, **MySQL**, and **Thymeleaf** for server-side rendering.

---

## 📌 Features

- **Student Management** — Add, view, edit, delete student records
- **Result Management** — Add, view, edit, delete exam results per student
- **Auto Grade Calculation** — Grades (A+ to F) and Pass/Fail status are auto-calculated based on marks
- **Search Functionality** — Search students by name or roll number
- **Form Validation** — Server-side validation with proper error messages
- **Entity Relationships** — One-to-Many mapping between Student and Result entities
- **Responsive Design** — Clean, mobile-friendly UI

---

## 🛠️ Tech Stack

| Layer          | Technology                        |
|----------------|-----------------------------------|
| Language       | Java 17                           |
| Framework      | Spring Boot 3.2.5                 |
| ORM            | Hibernate (via Spring Data JPA)   |
| Database       | MySQL                             |
| View Engine    | Thymeleaf                         |
| Build Tool     | Maven                             |
| Architecture   | MVC (Model-View-Controller)       |

---

## 📁 Project Structure

```
student-result-management/
├── src/main/java/com/student/resultmanagement/
│   ├── StudentResultManagementApplication.java    # Main entry point
│   ├── controller/
│   │   ├── HomeController.java                    # Root URL redirect
│   │   ├── StudentController.java                 # Student CRUD endpoints
│   │   └── ResultController.java                  # Result CRUD endpoints
│   ├── entity/
│   │   ├── Student.java                           # Student entity (JPA)
│   │   └── Result.java                            # Result entity (JPA)
│   ├── repository/
│   │   ├── StudentRepository.java                 # Student DAO layer
│   │   └── ResultRepository.java                  # Result DAO layer
│   └── service/
│       ├── StudentService.java                    # Student service interface
│       ├── ResultService.java                     # Result service interface
│       └── impl/
│           ├── StudentServiceImpl.java            # Student service implementation
│           └── ResultServiceImpl.java             # Result service implementation
├── src/main/resources/
│   ├── application.properties                     # App & DB configuration
│   ├── static/css/style.css                       # Stylesheet
│   └── templates/
│       ├── fragments/layout.html                  # Reusable fragments (navbar, footer)
│       ├── students/
│       │   ├── list.html                          # Student list page
│       │   ├── form.html                          # Add/Edit student form
│       │   └── view.html                          # Student detail + results
│       └── results/
│           └── form.html                          # Add/Edit result form
├── pom.xml                                        # Maven dependencies
└── README.md
```

---

## ⚙️ Prerequisites

Make sure you have the following installed on your system:

1. **Java 17** (or higher) — [Download](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
2. **Maven** — [Download](https://maven.apache.org/download.cgi)
3. **MySQL** — [Download](https://dev.mysql.com/downloads/mysql/)

To verify installation, run:
```bash
java -version
mvn -version
mysql --version
```

---

## 🚀 How to Run

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/student-result-management.git
cd student-result-management
```

### Step 2: Create MySQL Database

Open MySQL terminal or Workbench and run:

```sql
CREATE DATABASE student_result_db;
```

> **Note:** The application uses `spring.jpa.hibernate.ddl-auto=update`, so tables will be created automatically when you run the app.

### Step 3: Configure Database Credentials

Open `src/main/resources/application.properties` and update the MySQL username and password if different from default:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_result_db
spring.datasource.username=root
spring.datasource.password=root
```

### Step 4: Build & Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

Or run directly:
```bash
mvn spring-boot:run
```

### Step 5: Open in Browser

Navigate to:
```
http://localhost:8080
```

You will see the Student List page. Start adding students and their results!

---

## 📸 Application Flow

1. **Home Page** → Lists all students with search functionality
2. **Add Student** → Fill form with name, roll number, email, department, semester
3. **View Student** → See student details and their exam results
4. **Add Result** → Enter subject name and marks (grade auto-calculated)
5. **Edit / Delete** → Modify or remove student and result records

---

## 📊 Grade Calculation Logic

| Marks (%)  | Grade | Status |
|------------|-------|--------|
| 90 – 100   | A+    | PASS   |
| 80 – 89    | A     | PASS   |
| 70 – 79    | B+    | PASS   |
| 60 – 69    | B     | PASS   |
| 50 – 59    | C     | PASS   |
| 40 – 49    | D     | PASS   |
| 0 – 39     | F     | FAIL   |

---

## 🧩 OOP Principles Applied

- **Encapsulation** — Private fields with public getters/setters in entity classes
- **Abstraction** — Service interfaces define contracts without exposing implementation
- **Polymorphism** — Service implementations override interface methods; grade calculation adapts based on marks
- **Inheritance** — Repository interfaces extend `JpaRepository` inheriting CRUD methods

---

## 📝 API Endpoints (Internal MVC Routes)

| Method | URL                              | Description                    |
|--------|----------------------------------|--------------------------------|
| GET    | `/students`                      | List all students              |
| GET    | `/students/new`                  | Show add student form          |
| POST   | `/students/save`                 | Save new / updated student     |
| GET    | `/students/edit/{id}`            | Show edit student form         |
| GET    | `/students/delete/{id}`          | Delete a student               |
| GET    | `/students/view/{id}`            | View student with results      |
| GET    | `/results/add/{studentId}`       | Show add result form           |
| POST   | `/results/save/{studentId}`      | Save new / updated result      |
| GET    | `/results/edit/{id}`             | Show edit result form          |
| GET    | `/results/delete/{id}/{studentId}` | Delete a result              |

---

## 🤝 Contributing

Feel free to fork this repository and submit pull requests. For major changes, please open an issue first.

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
