
# 🧠 KnowVault
### Your Knowledge. Organized. Connected. Always Accessible.

<p align="center">
  <strong>A Personal Knowledge Management System Built with Java</strong>
</p>

<p align="center">
  Capture ideas. Organize information. Connect knowledge. 
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/JavaFX-21-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/SQLite-Database-003B57?style=for-the-badge&logo=sqlite&logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" />
  <img src="https://img.shields.io/badge/JUnit-5-green?style=for-the-badge&logo=junit5&logoColor=white" />
</p>

---

## ✨ About KnowVault

**KnowVault** is a Java-based desktop application designed to make personal knowledge management simple, organized, and efficient.

Developed as a collaborative academic project, KnowVault provides a centralized offline environment where users can capture notes, organize information into categories, search stored knowledge, and discover related content.

Built with JavaFX and powered by SQLite, the application combines an intuitive graphical interface with reliable local data storage.

**Our vision:** Create a personal knowledge space where information is not just stored but organized, accessible, and connected.

---

## 🚀 Core Capabilities

| Feature | Description |
|---|---|
| 📝 Knowledge Management | Capture and manage personal notes and information. |
| 🗂️ Categorization | Organize knowledge into meaningful categories. |
| 🔍 Search Functionality | Find stored information efficiently. |
| 🔗 Related Content | Discover connections between stored knowledge. |
| 💾 Offline Storage | Store information locally using SQLite. |
| ⚡ Background Processing | Execute time-consuming operations without blocking the UI. |
| 📊 Knowledge Tracking | Keep track of notes and recent activity. |
| 🖥️ Desktop Interface | Interact through a JavaFX graphical interface. |

---

## 🛠️ Technology Stack

Our application combines modern Java technologies to deliver a modular and maintainable desktop experience.

| Technology | Purpose |
|---|---|
| Java 21 | Core application development |
| JavaFX 21 | Desktop graphical user interface |
| JavaFX CSS | UI styling and customization |
| SQLite | Local persistent storage |
| JDBC | Database connectivity |
| Maven | Dependency and build management |
| JUnit 5 | Unit testing |

---

## 🏗️ System Architecture

KnowVault follows a **layered architecture** that separates application responsibilities into independent modules.

```text
                 KNOWVAULT
                     │
          ┌──────────┴──────────┐
          │        View         │
          │    JavaFX UI        │
          └──────────┬──────────┘
                     │
          ┌──────────▼──────────┐
          │     Controller      │
          │ User Interactions   │
          └──────────┬──────────┘
                     │
          ┌──────────▼──────────┐
          │       Service       │
          │   Business Logic    │
          └──────────┬──────────┘
                     │
          ┌──────────▼──────────┐
          │     Repository      │
          │   Data Operations   │
          └──────────┬──────────┘
                     │
          ┌──────────▼──────────┐
          │      Database       │
          │       SQLite        │
          └─────────────────────┘
```

### Project Structure

```text
KnowVault/
│
├── Model/          # Application data models
├── View/           # JavaFX user interface
├── Controller/     # User interaction handling
├── Service/        # Business logic
├── Repository/     # Database access operations
├── Database/       # SQLite database management
├── Utility/        # Reusable helper classes
├── Exception/      # Custom exception handling
│
├── src/test/       # Unit tests
├── pom.xml         # Maven configuration
└── README.md
```

### Application Workflow

1. **User Interaction:** Users interact with the JavaFX interface.
2. **Controller Layer:** Controllers receive and process user actions.
3. **Service Layer:** Services execute application business logic.
4. **Repository Layer:** Repositories perform database operations.
5. **Database Layer:** SQLite stores and retrieves information.
6. **Presentation:** Results are returned and displayed through the interface.

---

## ⚡ Performance & Multithreading

KnowVault uses background processing to maintain a responsive user experience.

Key implementation details:

- JavaFX background tasks for asynchronous operations.
- Fixed thread pool containing three threads.
- Daemon threads for background execution.
- Synchronized structures for managing shared activity and recent-note data.
- Separation of background operations from the JavaFX Application Thread.

These techniques help prevent time-consuming operations from interrupting the user interface.

---

## 💾 Database Management

KnowVault uses **SQLite** as its local database engine.

<pre>
~/.knowvault/
    └── knowvault.db
</pre>

### Why SQLite?

- No external database server required.
- Persistent local data storage.
- Lightweight and efficient.
- Supports offline accessibility.
- Easy integration through JDBC.

All application data is stored locally, allowing users to access their knowledge without depending on an internet connection.

---

## 🧪 Testing & Quality Assurance

KnowVault uses **JUnit 5** to validate essential application functionality.

<pre>
Testing Framework : JUnit 5
Recorded Results : 7 / 7 Tests Passed
Status           : All Recorded Tests Passed
</pre>

Testing focuses on:

- Application business logic.
- Data management operations.
- Core application functionality.
- Expected application behavior.

---

## ⚙️ Installation & Setup

Follow these steps to run KnowVault locally.

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK) 21
- Apache Maven
- Git

### 1. Clone the Repository

```bash
git clone <YOUR_REPOSITORY_URL>
```

### 2. Navigate to the Project

```bash
cd KnowVault
```

### 3. Build the Application

```bash
mvn clean install
```

### 4. Launch KnowVault

```bash
mvn javafx:run
```

### 5. Execute Unit Tests

```bash
mvn test
```

---

## 🎯 Project Objectives

KnowVault was developed to apply core programming concepts to a practical software engineering project.

Our key learning objectives include:

- Implementing Object-Oriented Programming principles.
- Applying the Java Collections Framework.
- Building desktop applications using JavaFX.
- Integrating SQLite through JDBC.
- Designing a modular layered architecture.
- Implementing exception handling.
- Understanding multithreading and concurrency.
- Practicing unit testing and debugging.
- Collaborating on a real-world software project.

---

## 🔮 Future Enhancements

We envision expanding KnowVault with additional capabilities:

| Planned Feature | Potential Improvement |
|---|---|
| ☁️ Cloud Synchronization | Synchronize knowledge across devices. |
| 🤖 AI Summarization | Generate intelligent note summaries. |
| 🕸️ Knowledge Graph | Visually explore connections between notes. |
| 📱 Cross-Device Access | Extend accessibility beyond desktop. |
| 💡 Smart Recommendations | Suggest related notes and information. |
| 📤 Import & Export | Support additional file formats. |

---

## 👥 Team & Collaboration

KnowVault is a collaborative academic software development project.

Throughout development, we gained practical experience in:

- Java Programming
- Object-Oriented Programming
- Java Collections Framework
- JavaFX Application Development
- Database Connectivity
- Multithreading
- Software Architecture
- Unit Testing & Debugging
- Team Collaboration

Building KnowVault allowed us to transform theoretical programming concepts into a functional desktop application.

---

## 📌 Conclusion

KnowVault demonstrates the power of Java in building practical, modular, and user-friendly desktop applications.

By integrating JavaFX, SQLite, JDBC, and the Java Collections Framework, we created an offline knowledge management platform focused on organizing information and making it easily accessible.

More than just a note management application, KnowVault represents our approach to building a structured and connected personal knowledge space.

<p align="center">
  <strong>🧠 KnowVault</strong>
  <br/>
  <em>Think Better. Organize Smarter. Remember More.</em>
</p>

---

<p align="center">
  Made with ❤️ and Java
</p>
