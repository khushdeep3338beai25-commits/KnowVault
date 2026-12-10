# KnowVault — 3D Smart Knowledge & Learning Management System

KnowVault is a Java 21 + JDBC + MySQL study workspace with a responsive HTML/CSS/JavaScript frontend. A small built-in Java HTTP server serves the UI and JSON API. The UI uses a real Three.js particle scene (bundled locally), Chart.js charts, and Lucide icons. Data stays in MySQL across restarts.

The interface uses an editorial visual design inspired by [NOVAK](https://novak.framer.ai/): oversized typography, spacious numbered sections, warm paper workspace pages, and a dark particle driven landing page. The original Java services, authentication, MySQL data model, and study features remain in place. The visual overrides live in `src/main/resources/web/editorial.css`, so the core UI and behavior remain easy to trace.

## Requirements

- JDK 21 (the Maven build targets Java 21)
- MySQL 8 Community Server and optionally MySQL Workbench
- Maven 3.9+ **or** the included Maven Wrapper (`mvnw`, `mvnw.cmd`)
- A modern browser with WebGL for the 3D background; the rest of the app works if WebGL is unavailable

## Setup with MySQL Workbench

1. Start MySQL Server. In Workbench, connect to your local server as an administrator.
2. Choose **File → Open SQL Script**, open `database.sql`, and click the lightning-bolt **Execute** button. This creates the `knowvault` database, tables, indexes, foreign keys, and demo data. Re-running the script keeps existing records and refreshes only the fixed sample rows.
3. In a new query tab, create a dedicated local database account (change the password):

   ```sql
   CREATE USER IF NOT EXISTS 'knowvault'@'localhost' IDENTIFIED BY 'change-me';
   GRANT SELECT, INSERT, UPDATE, DELETE ON knowvault.* TO 'knowvault'@'localhost';
   ```

4. Copy `config.example.properties` to `config.properties`. Set `db.user`, `db.password`, and if needed `db.url`. The file is excluded from Git and the ZIP. You can also use `KNOWVAULT_DB_URL`, `KNOWVAULT_DB_USER`, `KNOWVAULT_DB_PASSWORD`, and `KNOWVAULT_PORT` environment variables.
5. Run:

   ```bash
   ./mvnw test
   ./run.sh
   ```

6. Open [http://localhost:8080](http://localhost:8080).

Opening `src/main/resources/web/index.html` directly shows a styled preview and a launch prompt. Login, notes, analytics and other data features work only at the local server address above because they use the Java API and MySQL database.

On Windows, use `mvnw.cmd test` and `run.bat`. The ZIP includes `dist/KnowVault.jar` with runtime dependencies; the run scripts use it directly. To rebuild it, run `./mvnw package` and copy `target/knowvault-final-1.0.0-jar-with-dependencies.jar` to `dist/KnowVault.jar`. Run from this project folder so Java can read `config.properties`. The Maven Wrapper downloads Maven and dependencies the first time you rebuild. Frontend libraries are bundled locally with license notices in `licenses/`. Google Fonts are optional; system fonts are used offline.

### Demo login

| Email | Password |
| --- | --- |
| `demo@knowvault.local` | `KnowVault@123` |

The first server start replaces the demo password marker in `database.sql` with its SHA-256 digest. This login is intended for the local academic demo, not a public multi-user deployment. The server binds to `127.0.0.1` only.

## Run in an IDE

**VS Code:** Install Extension Pack for Java, open this folder, select JDK 21, let Maven import, run `com.knowvault.App` with working directory set to this folder. Run JUnit with the Java Test Runner. The easiest route is the integrated terminal: `./mvnw test` and `./run.sh`.

**IntelliJ IDEA:** Open `pom.xml` as a Maven project, set Project SDK and Maven JRE to JDK 21, run `com.knowvault.App` with working directory this folder, or run `exec:java`. Run `KnowVaultTest` for tests.

**Eclipse:** Import → Maven → Existing Maven Projects, select this folder, set Java 21, then Run As → Maven build with goal `exec:java`. For tests, Run As → JUnit Test on `KnowVaultTest`.

## What works

- Subjects, categories and collections: add, edit, delete
- Resources/bookmarks: CRUD, URL, type, subject, category, collection, tags, favorite, progress, search/filter/sort, grid/list, CSV/TXT export, CSV import
- Notes: CRUD, subject, category, tags, pin, search/filter/sort, CSV/TXT export, CSV import
- Study tasks: priorities, deadlines, completion and a priority queue
- Flashcards: CRUD and animated flip
- Quizzes: CRUD questions, answer attempts, correct/incorrect tracking and score
- Dashboard and analytics from live database records; recent activity and weekly chart
- Java Concepts Lab: live collections, threading, synchronization, producer–consumer, executor, JDBC metadata, Stream API and file demonstrations
- Scheduled deadline check on a daemon scheduler; heavier requests handled by a thread pool

CSV import accepts a header row. Resources recognize `title,description,url,kind`; notes recognize `title,content`. Exports include database columns; importing an export creates new records from the supported fields. A blank database shows empty states until data is added.

## Project layout

```text
database.sql                    MySQL schema and sample data
config.example.properties      database and port configuration template
src/main/java/com/knowvault/
  App.java                     local HTTP server and JSON routes
  database/Database.java        DriverManager connections and metadata
  repository/                   generic repository contract, validated JDBC DAO
  service/                      auth, analytics, file I/O, planner, Concepts Lab
  model/                        OOP knowledge-item model
  util/                         generic ID index
  exception/                    domain validation error
src/main/resources/web/         responsive frontend and bundled JS libraries
src/test/java/                  JUnit integration tests (isolated H2 MySQL mode)
```

See `ARCHITECTURE.md`, `SYLLABUS_MAPPING.md`, `TESTING.md`, and `VIVA_QUESTIONS.md` for the code walkthrough.
