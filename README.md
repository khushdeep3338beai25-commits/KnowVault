# 🧠 KnowVault

### Your Knowledge. Your Space. Your Growth.

<p align="center">
  <strong>A 3D-powered Smart Knowledge & Learning Management System</strong>
</p>

<p align="center">
  A modern, full-stack Java application designed to make learning, organizing knowledge, managing study resources, and tracking academic progress smarter and more engaging.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/JDBC-MySQL-blue?style=for-the-badge&logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/Frontend-HTML%20%7C%20CSS%20%7C%20JS-E34F26?style=for-the-badge&logo=html5&logoColor=white" />
  <img src="https://img.shields.io/badge/Three.js-3D%20Experience-black?style=for-the-badge&logo=threedotjs&logoColor=white" />
  <img src="https://img.shields.io/badge/Database-MySQL%208-4479A1?style=for-the-badge&logo=mysql&logoColor=white" />
</p>

---

## ✨ Overview

**KnowVault** is a comprehensive knowledge management and study workspace built using Java 21, JDBC, and MySQL, with a responsive web-based frontend.

It brings together everything needed for a productive learning experience — from organizing study materials and writing notes to managing deadlines, creating flashcards, taking quizzes, and monitoring academic progress.

The application combines a functional Java backend with an immersive frontend experience featuring a real-time Three.js particle environment, interactive analytics, and a refined editorial-inspired visual identity.

### 🌟 What makes KnowVault special?

- 🎨 **Immersive 3D Interface** — Interactive Three.js particle background.
- 📚 **Centralized Knowledge Hub** — Organize notes, bookmarks, resources, and collections.
- 📊 **Smart Analytics** — Visualize study activity and progress using Chart.js.
- 🧠 **Active Learning** — Practice with flashcards and quizzes.
- ⚡ **Java-Powered Backend** — Lightweight HTTP server with JSON API endpoints.
- 🗄️ **Persistent Storage** — MySQL database integration through JDBC.
- 🔐 **Authentication** — Login system with password hashing.
- 📱 **Responsive Experience** — Designed for desktop, tablet, and mobile devices.

---

## 🚀 Features

### 01. 📊 Dashboard & Analytics

- Overview of study resources, notes, and pending tasks.
- Recent activity tracking.
- Weekly study activity visualization.
- Live analytics generated from database records.
- Organized dashboard with useful study insights.

### 02. 📚 Resource Management

Manage all your learning resources in one place.

- Create, edit, and delete resources.
- Save bookmarks and external URLs.
- Organize resources by subject, category, and collection.
- Add tags and mark favorites.
- Track learning progress.
- Search, filter, and sort resources.
- Switch between grid and list layouts.
- Import and export CSV/TXT files.

### 03. 📝 Smart Notes

A dedicated workspace for managing study notes.

- Create, edit, and delete notes.
- Organize notes using subjects and categories.
- Add custom tags.
- Pin important notes.
- Search, filter, and sort notes.
- Import and export notes using CSV/TXT.

### 04. ✅ Study Planner

Stay organized and manage academic responsibilities.

- Create and manage study tasks.
- Set priorities and deadlines.
- Track task completion.
- Automatically organize tasks using a priority queue.
- Scheduled deadline checking.

### 05. 🧠 Flashcards

Make revision interactive and effective.

- Create and manage flashcards.
- Animated card-flipping experience.
- Organize learning material for quick revision.

### 06. 🎯 Quiz Management

Test your understanding and track performance.

- Create quizzes and questions.
- Attempt quizzes.
- Track correct and incorrect answers.
- Calculate quiz scores.
- Store quiz activity.

### 07. ☕ Java Concepts Lab

An interactive environment demonstrating important Java programming concepts.

| Concept | Demonstration |
|---|---|
| Collections Framework | Live collection operations |
| Multithreading | Thread execution |
| Synchronization | Thread-safe operations |
| Producer–Consumer | Inter-thread communication |
| Executor Framework | Thread pool execution |
| JDBC | Database metadata |
| Stream API | Functional data processing |
| File Handling | File operations |

### 08. 🔐 Authentication & Database

- User authentication.
- SHA-256 password hashing for the built-in demo login.
- JDBC-based database connectivity.
- Persistent MySQL storage.
- Validated database operations.
- Repository and service-layer architecture.

---

## 🎨 Design & User Experience

KnowVault features a premium editorial-inspired design influenced by modern Framer websites.

**Visual highlights:**

- Dark, cinematic landing page.
- Interactive 3D particle environment.
- Oversized typography and spacious layouts.
- Warm paper-inspired workspace pages.
- Numbered editorial sections.
- Smooth transitions and interactive components.
- Responsive navigation and layouts.
- Lucide icon system.

The frontend styling is organized separately in:

`src/main/resources/web/editorial.css`

This keeps the visual design easy to maintain without disturbing the original Java services and application functionality.

---

## 🛠️ Tech Stack

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,mysql,html,css,js,maven,git,github,vscode" />
</p>

| Layer | Technologies |
|---|---|
| Backend | Java 21 |
| Database Connectivity | JDBC |
| Database | MySQL 8 |
| HTTP Server | Java Built-in HTTP Server |
| API | JSON-based API |
| Frontend | HTML5, CSS3, JavaScript |
| 3D Graphics | Three.js |
| Data Visualization | Chart.js |
| Icons | Lucide |
| Build Tool | Maven 3.9+ |
| Testing | JUnit, H2 |
| Version Control | Git & GitHub |

---

## ⚙️ Installation & Setup

### Prerequisites

Make sure you have installed:

- [Java JDK 21](https://www.oracle.com/java/technologies/downloads/)
- [MySQL 8 Community Server](https://dev.mysql.com/downloads/mysql/)
- [MySQL Workbench](https://dev.mysql.com/downloads/workbench/) (optional)
- Maven 3.9+ or the included Maven Wrapper.
- A modern browser with WebGL support.

### 1. Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
cd KnowVault
```

### 2. Configure the Database

1. Start your MySQL Server.
2. Open MySQL Workbench.
3. Connect to your local MySQL instance.
4. Open `database.sql`.
5. Execute the SQL script.

This automatically creates:

- `knowvault` database.
- Required tables and indexes.
- Foreign key relationships.
- Demo records.

### 3. Create a Database User

Execute the following SQL commands in MySQL Workbench:

```sql
CREATE USER IF NOT EXISTS 'knowvault'@'localhost'
IDENTIFIED BY 'change-me';

GRANT SELECT, INSERT, UPDATE, DELETE
ON knowvault.*
TO 'knowvault'@'localhost';
```

### 4. Configure Application Properties

Copy:

```bash
cp config.example.properties config.properties
```

Update the database credentials inside `config.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/knowvault
db.user=knowvault
db.password=your-password
```

You can alternatively configure the application using environment variables:

```bash
KNOWVAULT_DB_URL
KNOWVAULT_DB_USER
KNOWVAULT_DB_PASSWORD
KNOWVAULT_PORT
```

**Important:** Never commit your actual database password or `config.properties` file to GitHub.

### 5. Run the Application

Run the tests:

```bash
./mvnw test
```

Start KnowVault:

```bash
./run.sh
```

For Windows:

```bash
mvnw.cmd test
run.bat
```

### 6. Open in Your Browser

Navigate to:

**http://localhost:8080**

Your KnowVault workspace is ready!

> **Note:** Opening `index.html` directly provides a styled preview. Authentication, database operations, analytics, and other application features require the Java HTTP server and MySQL connection.

---

## 🔑 Demo Login Credentials

Use the following credentials to explore the application:

| Field | Credentials |
|---|---|
| Email | `demo@knowvault.local` |
| Password | `KnowVault@123` |

> **Note:** The demo account is intended for local academic demonstration, not public multi-user deployment. The server binds to `127.0.0.1`.

---

## 📂 Project Structure

```text
KnowVault/
│
├── database.sql
├── config.example.properties
├── config.properties
├── run.sh
├── run.bat
├── pom.xml
│
├── src/
│   ├── main/
│   │   ├── java/com/knowvault/
│   │   │   ├── App.java
│   │   │   │
│   │   │   ├── database/
│   │   │   │   └── Database.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   └── Repository and JDBC DAO
│   │   │   │
│   │   │   ├── service/
│   │   │   │   ├── Authentication
│   │   │   │   ├── Analytics
│   │   │   │   ├── File I/O
│   │   │   │   ├── Study Planner
│   │   │   │   └── Java Concepts Lab
│   │   │   │
│   │   │   ├── model/
│   │   │   │   └── Knowledge Item
│   │   │   │
│   │   │   ├── util/
│   │   │   │   └── Generic ID Index
│   │   │   │
│   │   │   └── exception/
│   │   │       └── Domain Validation Error
│   │   │
│   │   └── resources/web/
│   │       ├── index.html
│   │       ├── editorial.css
│   │       └── Bundled Frontend Libraries
│   │
│   └── test/java/
│       └── JUnit Integration Tests
│
├── dist/
│   └── KnowVault.jar
│
├── licenses/
│
├── ARCHITECTURE.md
├── SYLLABUS_MAPPING.md
├── TESTING.md
└── VIVA_QUESTIONS.md
```

---

## 🏗️ Application Architecture

KnowVault follows a layered architecture that separates application responsibilities.

```text
              USER
                |
                v
       HTML / CSS / JavaScript
                |
                v
        Java HTTP Server
                |
                v
          JSON API Layer
                |
                v
          Service Layer
                |
                v
         Repository Layer
                |
                v
            JDBC
                |
                v
           MySQL 8
```

**Architecture highlights:**

- Separation of concerns.
- Reusable repository contracts.
- Validated JDBC data access.
- Dedicated service classes.
- Persistent relational database.
- Background deadline scheduler.
- Thread pool for heavier requests.

---

## 🧪 Testing

KnowVault includes JUnit integration tests using H2 in MySQL compatibility mode.

Run the complete test suite:

```bash
./mvnw test
```

Build the application:

```bash
./mvnw package
```

The project also includes a bundled executable JAR:

```text
dist/KnowVault.jar
```

The frontend libraries are bundled locally with license notices in the `licenses/` directory. Google Fonts are optional, allowing the application to use system fonts offline.

---

## 📖 Additional Documentation

Explore the documentation included with the project:

| Documentation | Description |
|---|---|
| `ARCHITECTURE.md` | Application architecture and code walkthrough |
| `SYLLABUS_MAPPING.md` | Mapping of project features to academic concepts |
| `TESTING.md` | Testing instructions and details |
| `VIVA_QUESTIONS.md` | Project viva preparation |

---

## 🎓 Academic Learning Outcomes

This project demonstrates the practical implementation of several core Computer Science concepts:

- Object-Oriented Programming.
- Java Collections Framework.
- Exception Handling.
- Multithreading and Synchronization.
- Executor Framework.
- JDBC and Database Connectivity.
- SQL and Relational Database Management.
- Repository and Service Design Patterns.
- HTTP Server and JSON API Development.
- File Handling and Data Import/Export.
- Data Visualization and Frontend Development.

---

## 🔮 Future Enhancements

Potential improvements for future versions:

- AI-powered study assistant.
- Smart revision recommendations.
- Spaced repetition scheduling.
- Advanced learning analytics.
- Cloud synchronization.
- Collaborative study workspaces.
- Personalized learning dashboards.

---

## 👨‍💻 Developer

**KnowVault — Smart Knowledge & Learning Management System**

Built with Java 21, JDBC, MySQL, and modern frontend technologies.

<p align="center">
  <strong>Organize Better. Learn Smarter. Grow Every Day. 🚀</strong>
</p>

---

<p align="center">
  <sub>© 2026 KnowVault. Built for smarter learning and knowledge management.</sub>
</p>
