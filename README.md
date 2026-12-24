# 🧠 KnowVault
### Your Knowledge. Your Space. Your Growth.

<div align="center">

  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/JDBC-Database%20Connectivity-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Three.js-3D%20Experience-black?style=for-the-badge&logo=threedotjs" />
  <img src="https://img.shields.io/badge/Maven-Build%20Tool-C71A36?style=for-the-badge&logo=apachemaven" />
  <img src="https://img.shields.io/badge/Frontend-HTML%20%7C%20CSS%20%7C%20JS-E34F26?style=for-the-badge" />

  <br/><br/>

  **A 3D-Powered Smart Knowledge & Learning Management System**

  An intelligent academic workspace that brings learning resources, notes, productivity tools, assessments, and performance analytics together in one platform.

</div>

---

## 📌 Table of Contents

- [Overview](#-overview)
- [Core Features](#-core-features)
- [What Makes KnowVault Special](#-what-makes-knowvault-special)
- [Interface and Experience](#-interface-and-experience)
- [Technology Stack](#-technology-stack)
- [System Architecture](#-system-architecture)
- [Project Structure](#-project-structure)
- [Installation and Setup](#-installation-and-setup)
- [Application Access](#-application-access)
- [Testing and Build](#-testing-and-build)
- [Documentation](#-documentation)
- [Java Concepts Implemented](#-java-concepts-implemented)
- [Future Enhancements](#-future-enhancements)
- [Project Information](#-project-information)

---

## ✨ Overview

**KnowVault** is a full-stack Smart Knowledge and Learning Management System developed using Java 21, JDBC, MySQL, HTML, CSS, and JavaScript.

It provides a centralized digital environment where students can organize academic resources, maintain notes, plan study schedules, create flashcards, attempt quizzes, and monitor their learning progress.

Unlike traditional resource-management applications, KnowVault combines a powerful Java backend with an immersive Three.js-powered visual experience.

The platform focuses on three essential principles:

- **Organize:** Keep notes, documents, resources, and learning materials structured.
- **Learn:** Practice through flashcards, quizzes, and subject-based resources.
- **Improve:** Track productivity, academic activity, and learning performance.

> One workspace. Every resource. Smarter learning.

---

## 🚀 Core Features

| Module | Features |
|---|---|
| 📊 Dashboard | Learning overview, activity statistics, resources, and task summaries. |
| 📚 Resource Hub | Create, edit, search, filter, bookmark, and organize learning resources. |
| 📝 Smart Notes | Categorized notes, tags, favorites, and note management. |
| 📅 Study Planner | Tasks, deadlines, priority management, and study planning. |
| 🧠 Flashcards | Create and practice interactive question-and-answer cards. |
| 🎯 Quiz Center | Create quizzes, attempt questions, and calculate scores automatically. |
| ☕ Java Concepts Lab | Explore Collections, JDBC, Streams, multithreading, and Java concepts. |
| 📈 Analytics | Visualize learning activity, resources, tasks, and performance. |
| 🔐 Authentication | Login-based application access. |

---

## 🌟 What Makes KnowVault Special?

### 01. Immersive 3D Experience

- Interactive Three.js particle environment.
- Cinematic dark landing page.
- Smooth transitions and interactive elements.
- Modern editorial-inspired visual design.
- Engaging navigation and animations.

### 02. Intelligent Knowledge Organization

- Centralized resource management.
- Subject-based categorization.
- Tags, favorites, and bookmarks.
- Search, filtering, and sorting.
- Grid and list viewing modes.

### 03. Smart Productivity Management

- Create and manage study tasks.
- Set deadlines and priorities.
- Track pending and completed tasks.
- Automatic task prioritization.
- Background deadline checking.

### 04. Interactive Learning Environment

- Create custom flashcards.
- Practice through interactive revision.
- Create and attempt quizzes.
- Automatic score calculation.
- Track correct and incorrect answers.

### 05. Learning Analytics

- Weekly study activity.
- Resource and task statistics.
- Database-driven analytics.
- Interactive Chart.js visualizations.
- Performance monitoring.

### 06. Java-Powered Backend

- Java 21 application backend.
- Built-in Java HTTP server.
- JSON-based API endpoints.
- JDBC database connectivity.
- Repository and service architecture.
- Persistent MySQL storage.
- Thread-pool-based request handling.

---

## 🎨 Interface and Experience

KnowVault combines an immersive landing experience with a clean, editorial-style application workspace.

| Design Element | Experience |
|---|---|
| Landing Page | Cinematic dark interface with animated 3D particles. |
| Workspace | Warm paper-inspired backgrounds and structured layouts. |
| Typography | Oversized headlines and editorial typography. |
| Navigation | Organized sections and intuitive interactions. |
| Analytics | Interactive charts and visual statistics. |
| Responsiveness | Desktop, tablet, and mobile layouts. |

### Design Philosophy

The interface follows a balance between visual storytelling and practical usability.

- Minimal visual clutter.
- Consistent spacing and typography.
- Smooth transitions.
- Clear content hierarchy.
- Responsive layouts.
- Interactive visual elements.

---

## 🛠️ Technology Stack

<div align="center">

  <img src="https://skillicons.dev/icons?i=java,mysql,html,css,js,maven,git,github,vscode" />

</div>

| Category | Technology |
|---|---|
| Programming Language | Java 21 |
| Backend | Java HTTP Server |
| Database | MySQL 8 |
| Database Connectivity | JDBC |
| API Communication | JSON-based REST-style endpoints |
| Frontend | HTML5, CSS3, JavaScript |
| 3D Graphics | Three.js |
| Data Visualization | Chart.js |
| Icons | Lucide |
| Build Tool | Maven 3.9+ |
| Testing | JUnit 5, H2 |
| Version Control | Git and GitHub |
| Development Environment | Visual Studio Code |

---

## 🏗️ System Architecture

KnowVault follows a layered architecture that separates presentation, application logic, and database operations.

```text
                  USER
                    |
                    v
          HTML / CSS / JAVASCRIPT
                    |
                    v
             JAVA HTTP SERVER
                    |
                    v
                JSON API
                    |
                    v
              SERVICE LAYER
           (Business Logic)
                    |
                    v
            REPOSITORY LAYER
          (Database Operations)
                    |
                    v
                  JDBC
                    |
                    v
                MYSQL 8
```

### Architecture Components

| Layer | Responsibility |
|---|---|
| Presentation Layer | Displays the application interface and handles user interactions. |
| HTTP Server | Handles incoming HTTP requests and serves frontend resources. |
| API Layer | Processes JSON-based requests and responses. |
| Service Layer | Implements application business logic. |
| Repository Layer | Manages database queries and persistence. |
| JDBC Layer | Establishes communication between Java and MySQL. |
| Database Layer | Stores application data using relational tables. |

### Key Architectural Principles

- Separation of concerns.
- Reusable repository contracts.
- Dedicated service classes.
- Structured exception handling.
- Persistent relational storage.
- Background task scheduling.
- Thread-pool-based request processing.

---

## 📂 Project Structure

```text
KnowVault/
│
├── database.sql
├── config.example.properties
├── pom.xml
├── run.sh
├── run.bat
│
├── src/
│   │
│   ├── main/
│   │   │
│   │   ├── java/com/knowvault/
│   │   │   ├── App.java
│   │   │   ├── database/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── model/
│   │   │   ├── util/
│   │   │   └── exception/
│   │   │
│   │   └── resources/
│   │       └── web/
│   │           ├── index.html
│   │           ├── editorial.css
│   │           └── frontend assets and libraries
│   │
│   └── test/
│       └── java/
│           └── JUnit Integration Tests
│
├── dist/
│   └── KnowVault.jar
│
├── licenses/
│
├── ARCHITECTURE.md
├── SYLLABUS_MAPPING.md
├── TESTING.md
├── VIVA_QUESTIONS.md
│
└── README.md
```

---

## ⚙️ Installation and Setup

Follow these steps to run KnowVault locally.

### Prerequisites

Make sure the following tools are installed:

- Java Development Kit (JDK) 21.
- MySQL 8 Community Server.
- MySQL Workbench (optional).
- Maven 3.9+ or the included Maven Wrapper.
- Modern web browser with WebGL support.

### 1. Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
cd KnowVault
```

### 2. Configure the Database

Start your MySQL server.

Execute the provided `database.sql` file using MySQL Workbench or the MySQL command-line client.

The script initializes the KnowVault database and its required tables, indexes, relationships, and demo records.

### 3. Create a Database User

Execute the following SQL commands:

```sql
CREATE USER IF NOT EXISTS 'knowvault'@'localhost'
IDENTIFIED BY 'change-me';

GRANT SELECT, INSERT, UPDATE, DELETE
ON knowvault.*
TO 'knowvault'@'localhost';
```

### 4. Configure Database Credentials

Create your local configuration file:

```bash
cp config.example.properties config.properties
```

Update the database connection settings:

```properties
db.url=jdbc:mysql://localhost:3306/knowvault
db.user=knowvault
db.password=your-password
```

Alternatively, configure the following environment variables if supported by your application:

```text
KNOWVAULT_DB_URL
KNOWVAULT_DB_USER
KNOWVAULT_DB_PASSWORD
KNOWVAULT_PORT
```

**Security Note:** Never upload actual database credentials or your private `config.properties` file to GitHub.

### 5. Run the Tests

Using Maven Wrapper:

```bash
./mvnw test
```

Or using installed Maven:

```bash
mvn test
```

### 6. Launch KnowVault

**macOS / Linux**

```bash
chmod +x run.sh
./run.sh
```

**Windows**

```bash
run.bat
```

### 7. Open the Application

Once the server starts, open:

```text
http://localhost:8080
```

Your KnowVault workspace is ready!

---

## 🔐 Application Access

KnowVault provides a login-based authentication interface.

For local academic demonstration, the project includes the following demo account, provided the database has been initialized with its seed records.

| Field | Demo Credentials |
|---|---|
| Email | `demo@knowvault.local` |
| Password | `KnowVault@123` |

**Note:** Change demo credentials before any public deployment. Do not use demonstration credentials for real accounts.

---

## 🧪 Testing and Build

KnowVault includes automated testing using JUnit and H2 for database testing.

### Run Tests

```bash
./mvnw test
```

### Build the Application

```bash
./mvnw package
```

### Expected Application Artifact

```text
dist/KnowVault.jar
```

The generated JAR location depends on the configured Maven build process.

### Testing Areas

- Database connectivity.
- Repository operations.
- Service-layer functionality.
- Data validation.
- Exception handling.
- API request processing.
- Database interactions.

---

## 📖 Project Documentation

Additional documentation is organized into separate files.

| Documentation | Description |
|---|---|
| `ARCHITECTURE.md` | Technical architecture and application workflow. |
| `SYLLABUS_MAPPING.md` | Mapping between academic syllabus concepts and project implementation. |
| `TESTING.md` | Testing methodology and execution instructions. |
| `VIVA_QUESTIONS.md` | Important project viva questions and answers. |

---

## 🎓 Java Concepts Implemented

KnowVault demonstrates the practical application of important Java and Computer Science concepts.

| Concept | Application |
|---|---|
| Object-Oriented Programming | Models, services, and reusable classes. |
| Java Collections Framework | Managing application data. |
| HashMap | Key-value data organization. |
| PriorityQueue | Priority-based task management. |
| Exception Handling | Handling application and database errors. |
| Multithreading | Concurrent request processing. |
| Synchronization | Coordinating shared resources where required. |
| Executor Framework | Managing background tasks and thread execution. |
| JDBC | Java-to-MySQL connectivity. |
| SQL | Database queries and data management. |
| Transactions | Managing database operations. |
| HTTP Server | Handling client-server communication. |
| JSON APIs | Structured data exchange. |
| Java Stream API | Collection processing and data transformation. |
| File Handling | CSV/TXT import and export. |
| Scheduling | Background deadline checking. |

---

## 🔮 Future Enhancements

KnowVault has opportunities for further development and innovation.

- AI-powered study assistant.
- Personalized learning recommendations.
- Smart revision scheduling.
- Spaced repetition algorithms.
- Advanced learning analytics.
- Cloud-based synchronization.
- Collaborative study environments.
- Personalized academic dashboards.

---

## 👨‍💻 Project Information

**Project Name:** KnowVault

**Project Title:** 3D Smart Knowledge & Learning Management System

**Project Category:** Full-Stack Java Application

**Backend:** Java 21, JDBC, MySQL

**Frontend:** HTML, CSS, JavaScript

**Visualization:** Three.js and Chart.js

**Build System:** Maven

Developed as an academic software engineering project to demonstrate the practical integration of Java programming, database management, backend development, frontend technologies, and interactive visualization.

---

<div align="center">

  <h2>Organize Better. Learn Smarter. Grow Every Day. 🚀</h2>

  **KNOWVAULT**

  *Where Knowledge Meets Innovation.*

  <br/>

  <sub>© 2026 KnowVault. All rights reserved.</sub>

</div>
