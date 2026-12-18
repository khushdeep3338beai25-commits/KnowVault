# 🧠 KnowVault
### Your Knowledge. Your Space. Your Growth.

<p align="center">
  <img src="https://img.shields.io/badge/JAVA-21-orange?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/MYSQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/JDBC-Database%20Connectivity-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/THREE.JS-3D%20Experience-black?style=for-the-badge&logo=threedotjs" />
  <img src="https://img.shields.io/badge/STATUS-Active-success?style=for-the-badge" />
</p>

<p align="center">
  <strong>A 3D-Powered Smart Knowledge & Learning Management System</strong>
  <br/>
  Transform the way you organize knowledge, manage learning resources, and track academic progress.
</p>

---

## ✨ Introducing KnowVault

**KnowVault** is a modern, full-stack knowledge and learning management platform designed to bring your entire academic world into one intelligent workspace.

Built with **Java 21, JDBC, MySQL, HTML, CSS, and JavaScript**, it combines powerful backend functionality with an immersive, interactive 3D experience.

From organizing notes and managing resources to planning study sessions, creating flashcards, attempting quizzes, and visualizing performance — KnowVault makes learning structured, engaging, and productive.

**One workspace. Every resource. Smarter learning.**

---

## 🚀 Explore the Experience

| Feature | What You Can Do |
|---|---|
| 📊 Dashboard | Monitor resources, tasks, activity, and learning progress. |
| 📚 Resource Hub | Create, organize, search, bookmark, and manage study resources. |
| 📝 Smart Notes | Maintain categorized notes with tags and favorites. |
| ✅ Study Planner | Manage deadlines, priorities, and study tasks. |
| 🧠 Flashcards | Create interactive flashcards for quick revision. |
| 🎯 Quiz Center | Create quizzes, attempt questions, and calculate scores. |
| ☕ Java Concepts Lab | Explore Collections, JDBC, Streams, multithreading, and more. |
| 📈 Analytics | Visualize academic activity through interactive charts. |
| 🔐 Authentication | Access the application through a login system. |

---

## 🌟 What Makes KnowVault Different?

### 01 — Immersive 3D Experience
- Interactive Three.js particle environment.
- Cinematic dark landing page.
- Smooth transitions and modern interactions.
- Premium typography and editorial-inspired layouts.

### 02 — Intelligent Knowledge Organization
- Centralized notes and learning resources.
- Subject-based categorization.
- Tags, favorites, and bookmarks.
- Powerful search, filtering, and sorting.
- Grid and list viewing modes.

### 03 — Productivity & Planning
- Task creation and management.
- Deadline and priority tracking.
- Automatic task prioritization.
- Background deadline checking.

### 04 — Active Learning
- Interactive flashcards.
- Custom quiz creation.
- Automatic score calculation.
- Correct and incorrect answer tracking.

### 05 — Performance Analytics
- Weekly study activity.
- Resource and task statistics.
- Database-driven analytics.
- Interactive Chart.js visualizations.

### 06 — Powerful Java Backend
- Java built-in HTTP server.
- JSON-based API endpoints.
- JDBC database connectivity.
- Layered repository and service architecture.
- Persistent MySQL storage.

---

## 🎨 Interface & Design

KnowVault combines a sophisticated editorial aesthetic with an interactive learning environment.

- **Cinematic Landing Page:** Dark visual atmosphere with animated 3D particles.
- **Editorial Workspace:** Warm paper-inspired pages and spacious layouts.
- **Typography:** Oversized headlines and carefully structured content.
- **Interactions:** Smooth transitions and responsive components.
- **Visualization:** Interactive charts and learning statistics.
- **Responsive Design:** Desktop, tablet, and mobile support.

---

## 🛠️ Technology Stack

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,mysql,html,css,js,maven,git,github,vscode" />
</p>

| Category | Technology |
|---|---|
| Backend | Java 21 |
| Database | MySQL 8 |
| Connectivity | JDBC |
| Server | Java Built-in HTTP Server |
| API | JSON-based REST-style endpoints |
| Frontend | HTML5, CSS3, JavaScript |
| 3D Graphics | Three.js |
| Charts | Chart.js |
| Icons | Lucide |
| Build Tool | Maven 3.9+ |
| Testing | JUnit, H2 |
| Version Control | Git & GitHub |

---

## 🏗️ System Architecture

KnowVault follows a layered architecture to maintain clean separation between the frontend, business logic, and database operations.

```text
              USER
                |
                v
        HTML / CSS / JavaScript
                |
                v
         JAVA HTTP SERVER
                |
                v
            JSON API
                |
                v
          SERVICE LAYER
                |
                v
        REPOSITORY LAYER
                |
                v
               JDBC
                |
                v
             MYSQL 8
```

### Architecture Highlights

- Separation of concerns.
- Reusable repository contracts.
- Dedicated service classes.
- Validated database operations.
- Persistent relational storage.
- Background task scheduling.
- Thread-pool-based request handling.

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
│   ├── main/
│   │   ├── java/com/knowvault/
│   │   │   ├── App.java
│   │   │   ├── database/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── model/
│   │   │   ├── util/
│   │   │   └── exception/
│   │   │
│   │   └── resources/web/
│   │       ├── index.html
│   │       ├── editorial.css
│   │       └── frontend libraries
│   │
│   └── test/java/
│       └── JUnit Integration Tests
│
├── dist/
│   └── KnowVault.jar
│
├── licenses/
├── ARCHITECTURE.md
├── SYLLABUS_MAPPING.md
├── TESTING.md
└── VIVA_QUESTIONS.md
```

---

## ⚙️ Installation & Setup

### Prerequisites

Install the following before running KnowVault:

- Java JDK 21
- MySQL 8 Community Server
- MySQL Workbench (optional)
- Maven 3.9+ or Maven Wrapper
- Modern web browser with WebGL support

### 1. Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
cd KnowVault
```

### 2. Configure MySQL

Start your MySQL server and execute the provided `database.sql` file in MySQL Workbench.

The script creates:

- KnowVault database.
- Required tables and indexes.
- Foreign key relationships.
- Demo records.

### 3. Create Database User

```sql
CREATE USER IF NOT EXISTS 'knowvault'@'localhost'
IDENTIFIED BY 'change-me';

GRANT SELECT, INSERT, UPDATE, DELETE
ON knowvault.*
TO 'knowvault'@'localhost';
```

### 4. Configure Application

Create your configuration file:

```bash
cp config.example.properties config.properties
```

Update the database credentials:

```properties
db.url=jdbc:mysql://localhost:3306/knowvault
db.user=knowvault
db.password=your-password
```

Alternatively, use environment variables:

```text
KNOWVAULT_DB_URL
KNOWVAULT_DB_USER
KNOWVAULT_DB_PASSWORD
KNOWVAULT_PORT
```

**Security:** Never commit your actual database password or `config.properties` file to GitHub.

### 5. Run Tests

```bash
./mvnw test
```

### 6. Launch KnowVault

macOS / Linux:

```bash
./run.sh
```

Windows:

```bash
run.bat
```

### 7. Open the Application

```text
http://localhost:8080
```

You're ready to explore KnowVault!

---

## 🔑 Demo Login

| Field | Credentials |
|---|---|
| Email | `demo@knowvault.local` |
| Password | `KnowVault@123` |

*The demo account is intended for local academic demonstration.*

---

## 🧪 Testing & Build

KnowVault includes automated tests using JUnit and H2 in MySQL compatibility mode.

**Run tests:**

```bash
./mvnw test
```

**Build the application:**

```bash
./mvnw package
```

**Executable JAR:**

```text
dist/KnowVault.jar
```

---

## 📖 Project Documentation

| File | Description |
|---|---|
| `ARCHITECTURE.md` | System architecture and technical walkthrough. |
| `SYLLABUS_MAPPING.md` | Mapping between project features and academic concepts. |
| `TESTING.md` | Testing approach and instructions. |
| `VIVA_QUESTIONS.md` | Important project viva questions and answers. |

---

## 🎓 Concepts Implemented

KnowVault demonstrates the practical application of core Computer Science and Java concepts:

- Object-Oriented Programming.
- Java Collections Framework.
- HashMap and PriorityQueue.
- Exception Handling.
- Multithreading and Synchronization.
- Executor Framework.
- JDBC and SQL.
- Database Transactions.
- Repository and Service Architecture.
- HTTP Server and JSON APIs.
- File Handling and CSV/TXT Import & Export.
- Java Stream API.
- Data Visualization.

---

## 🔮 Future Scope

KnowVault is designed with room for further innovation.

- AI-powered study assistant.
- Personalized learning recommendations.
- Smart revision scheduling.
- Spaced repetition algorithms.
- Advanced learning analytics.
- Cloud-based synchronization.
- Collaborative study environments.

---

## 👨‍💻 About the Project

**KnowVault — Smart Knowledge & Learning Management System**

A Java-based academic project combining backend engineering, database management, frontend development, and interactive 3D visualization into one unified platform.

---

<p align="center">
  <h3 align="center">Organize Better. Learn Smarter. Grow Every Day. 🚀</h3>
  <p align="center">
    <strong>KNOWVAULT</strong> — Where Knowledge Meets Innovation.
  </p>
</p>

<p align="center">
  <sub>© 2026 KnowVault. All rights reserved.</sub>
</p>
