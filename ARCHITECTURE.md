# Architecture and data flow

```mermaid
flowchart LR
  Browser[HTML/CSS/JavaScript UI] -->|JSON over localhost| Server[App.java HTTP server]
  Server --> Auth[AuthService]
  Server --> DAO[JdbcDao + TableSpec]
  Server --> Services[Analytics / Study / File / Lab services]
  Services --> DAO
  DAO --> DB[Database.java / JDBC DriverManager]
  DB --> MySQL[(MySQL 8)]
```

The frontend never executes SQL. `App.java` validates routes and session tokens and delegates work. `JdbcDao` allows only predefined table and field names; values use `PreparedStatement` parameters. Create/update operations wrap their base row and tag changes in a transaction, with `commit()` or `rollback()`. `Database.java` owns the connection URL. The HTTP server uses a fixed worker pool so database work does not block the browser's UI thread.

The one-user demo session token is kept in memory, so a server restart asks for login again. Records remain in MySQL. The local frontend stores the token in browser storage. This is an academic local server, not hardened internet hosting.

## ER diagram

```mermaid
erDiagram
  USERS ||--o{ SUBJECTS : owns
  USERS ||--o{ COLLECTIONS : owns
  USERS ||--o{ CATEGORIES : owns
  USERS ||--o{ RESOURCES : saves
  USERS ||--o{ NOTES : writes
  USERS ||--o{ STUDY_TASKS : plans
  USERS ||--o{ FLASHCARDS : creates
  USERS ||--o{ QUIZ_QUESTIONS : creates
  USERS ||--o{ QUIZ_ATTEMPTS : makes
  USERS ||--o{ ACTIVITY_LOGS : generates
  SUBJECTS ||--o{ RESOURCES : groups
  SUBJECTS ||--o{ NOTES : groups
  SUBJECTS ||--o{ STUDY_TASKS : groups
  SUBJECTS ||--o{ FLASHCARDS : groups
  SUBJECTS ||--o{ QUIZ_QUESTIONS : groups
  COLLECTIONS ||--o{ RESOURCES : contains
  CATEGORIES ||--o{ RESOURCES : classifies
  CATEGORIES ||--o{ NOTES : classifies
  RESOURCES ||--o{ RESOURCE_TAGS : has
  NOTES ||--o{ NOTE_TAGS : has
  TAGS ||--o{ RESOURCE_TAGS : labels
  TAGS ||--o{ NOTE_TAGS : labels
  QUIZ_QUESTIONS ||--o{ QUIZ_ATTEMPTS : answered_by
```

## Use-case diagram

```mermaid
flowchart LR
  Student((Student)) --> Login[Sign in]
  Student --> Organize[Manage subjects, categories, collections]
  Student --> Library[Save, search and export resources]
  Student --> Notes[Write and pin notes]
  Student --> Planner[Plan and complete study tasks]
  Student --> Practice[Flip flashcards and take quizzes]
  Student --> Analytics[Review progress and activity]
  Student --> Lab[Run Java Concepts Lab]
```

## Main API paths

`POST /api/login`; CRUD with GET/POST/PUT/DELETE at `/api/resources`, `/api/notes`, `/api/subjects`, `/api/categories`, `/api/collections`, `/api/study_tasks`, `/api/flashcards`, `/api/quiz_questions`; `POST /api/quiz`; `GET /api/analytics`; `GET /api/queue`; `GET /api/lab/{demo}`; `GET /api/export/{notes|resources}?format=csv|txt`; `POST /api/import/{notes|resources}`. Authenticated calls carry `Authorization: Bearer <token>`.
