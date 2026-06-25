# Student Management System

**SCSJ4383 – Software Construction | Assignment 2 (Part A: Frameworks and REST)**

A simple Student Management System built with **Spring Boot** (framework) that
provides FIVE functionalities through a web UI, with TWO of them additionally
exposed as **RESTful web-services**.

---

## 1. Framework: Spring Boot

| Item        | Choice |
|-------------|--------|
| Framework   | Spring Boot 3.2.5 |
| Language    | Java 17 |
| View layer  | Thymeleaf |
| Persistence | Spring Data JPA + H2 (in-memory DB) |
| Build tool  | Maven |

## 2. Five Functionalities

| # | Functionality        | Web URL                       |
|---|----------------------|-------------------------------|
| 1 | List all students    | `GET  /students`              |
| 2 | Add a new student    | `GET  /students/new`  + `POST /students` |
| 3 | Edit a student       | `GET  /students/edit/{id}` + `POST /students/edit/{id}` |
| 4 | Delete a student     | `GET  /students/delete/{id}`  |
| 5 | Search students      | `GET  /students/search?keyword=...` |

## 3. Two RESTful Web-Services

The same `Student` resource is also exposed as JSON through
`StudentRestController` at `/api/students`.

| # | REST endpoint                | Functionality            |
|---|------------------------------|--------------------------|
| 1 | `GET  /api/students`         | Retrieve all students (JSON) — REST version of "List" |
| 2 | `POST /api/students`         | Create a new student (JSON) — REST version of "Add" |

Bonus endpoints (also useful for the Postman demo):
- `GET    /api/students/{id}`
- `PUT    /api/students/{id}`
- `DELETE /api/students/{id}`

---

## How to run

Prerequisites: **Java 17+** and **Maven 3.8+**.

```bash
# from inside the student-management/ folder
mvn spring-boot:run
```

Then open:
- Web UI:        http://localhost:8080/students
- H2 console:    http://localhost:8080/h2-console  (JDBC URL: `jdbc:h2:mem:studentdb`)
- REST root:     http://localhost:8080/api/students

Sample data is auto-loaded from `src/main/resources/data.sql` on startup.

---

## Testing the REST endpoints

### GET all students
```bash
curl http://localhost:8080/api/students
```

### POST create a new student
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
        "matricNo": "A21EC0099",
        "name": "Test Student",
        "email": "test@graduate.utm.my",
        "program": "Computer Science",
        "year": 2
      }'
```

### GET one
```bash
curl http://localhost:8080/api/students/1
```

### PUT update
```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{
        "matricNo": "A21EC0001",
        "name": "Ahmad Hakim (updated)",
        "email": "ahmad@graduate.utm.my",
        "program": "Computer Science",
        "year": 4
      }'
```

### DELETE
```bash
curl -X DELETE http://localhost:8080/api/students/1
```

---

## Project structure

```
student-management/
├── pom.xml
├── README.md
└── src/main/
    ├── java/com/utm/studentmgmt/
    │   ├── StudentManagementApplication.java       <- Spring Boot entry point
    │   ├── model/Student.java                      <- JPA entity
    │   ├── repository/StudentRepository.java       <- Spring Data JPA
    │   ├── service/StudentService.java             <- Business logic
    │   └── controller/
    │       ├── StudentController.java              <- MVC (HTML) — 5 functionalities
    │       └── StudentRestController.java          <- REST API — 2 functionalities
    └── resources/
        ├── application.properties
        ├── data.sql                                <- seed data
        ├── static/css/style.css
        └── templates/
            ├── list.html
            ├── add.html
            └── edit.html
```

---

## Video script (< 2 minutes)

Use this outline for your demo recording. Aim for ~20–25 seconds per section.

**0:00 – Intro (10s)**
> "Hi, I'm <your name>. For Assignment 2 I built a Student Management System
> using the Spring Boot framework. It has 5 functionalities and 2 RESTful
> web-services."

**0:10 – Framework setup (30s)** — show `pom.xml`
> "I used Spring Boot 3.2 with Java 17. The framework was set up by adding
> these starters in `pom.xml`: `spring-boot-starter-web` for HTTP, `-thymeleaf`
> for HTML views, `-data-jpa` for persistence, and the H2 in-memory database.
> The main entry point is `StudentManagementApplication.java` annotated with
> `@SpringBootApplication`. Running `mvn spring-boot:run` starts the embedded
> Tomcat server on port 8080."

**0:40 – REST setup (25s)** — show `StudentRestController.java`
> "The RESTful web-services live in `StudentRestController`. The class is
> annotated with `@RestController` and `@RequestMapping("/api/students")`.
> `@GetMapping` returns a list of students as JSON, and `@PostMapping` accepts
> a `@RequestBody` Student and persists it. Spring Boot handles JSON
> serialization automatically via Jackson."

**1:05 – Web demo (35s)**
> Walk through the web UI: list students → add a new one → search → edit → delete.

**1:40 – REST demo (20s)** — use Postman or curl
> Run `GET /api/students` (show JSON), then `POST /api/students` with a body,
> then `GET /api/students` again to show the new record.

**2:00 – End.**

---

## Submission checklist

- [ ] Push this folder to a new GitHub repo (public or shared with marker).
- [ ] Record the demo video (≤ 2 min, .mp4, ≤ 200 MB).
- [ ] Submit GitHub link + video to E-Learning.
