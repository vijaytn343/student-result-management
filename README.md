# Student Result Management System

A RESTful API built with **Spring Boot 3.x**, **Spring Data JPA**, and **MySQL** to manage student academic results.

---

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Validation
- MySQL
- Lombok
- Maven

---

## Project Structure

```
src/main/java/com/vijay/studentresult/
├── controller/         → REST controllers (StudentController, ResultController)
├── service/            → Service interfaces
├── serviceimpl/        → Service implementations
├── repository/         → JPA repositories
├── entity/             → JPA entities (Student, Result)
├── dto/                → Request DTOs (StudentDTO, ResultDTO)
├── exception/          → Custom exceptions + GlobalExceptionHandler
└── response/           → ApiResponse wrapper
```

---

## Database Setup

1. Install MySQL and start the server
2. Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_result_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_password
```

The database `student_result_db` will be created automatically on first run.

---

## How to Run

```bash
# Clone the project
git clone https://github.com/vijaytn343/student-result-management.git

# Navigate to project folder
cd student-result-management

# Run the project
./mvnw spring-boot:run
```

Server starts at: `http://localhost:8080`

---

## API Endpoints

### Student APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/students` | Add a new student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

### Result APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/students/{studentId}/results` | Add result for a student |
| GET | `/api/students/{studentId}/results` | Get all results of a student |
| GET | `/api/results/{resultId}` | Get result by ID |
| PUT | `/api/results/{resultId}` | Update result |
| DELETE | `/api/results/{resultId}` | Delete result |

---

## Sample Requests

### Add Student
```json
POST /api/students
{
  "name": "Vijay TN",
  "email": "vijay@example.com",
  "department": "Computer Science"
}
```

### Add Result
```json
POST /api/students/1/results
{
  "subject": "Java Programming",
  "marks": 85
}
```

### Sample Response
```json
{
  "success": true,
  "message": "Student added successfully",
  "data": {
    "studentId": 1,
    "name": "Vijay TN",
    "email": "vijay@example.com",
    "department": "Computer Science"
  }
}
```

---

## Grade Calculation (Auto)

Grades are automatically calculated based on marks:

| Marks | Grade |
|-------|-------|
| 90-100 | O |
| 80-89 | A+ |
| 70-79 | A |
| 60-69 | B+ |
| 50-59 | B |
| Below 50 | F |

---

## Key Features

- CRUD operations for Student and Result
- One-to-Many relationship (Student → Results)
- Auto grade calculation using `@PrePersist` and `@PreUpdate`
- Input validation using `@Valid` and `@NotBlank`, `@Email`, `@Min`, `@Max`
- Global exception handling using `@RestControllerAdvice`
- Duplicate email check before saving student
- Consistent API response format using `ApiResponse<T>` wrapper
- Cascading delete — deleting a student removes all their results automatically
