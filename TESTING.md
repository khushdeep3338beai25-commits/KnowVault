# Testing and evidence

Run `./mvnw test` with JDK 21 and Maven dependencies available. The JUnit suite uses an isolated in-memory H2 database in MySQL compatibility mode; it does not overwrite the real MySQL data.

| Test | What it verifies |
| --- | --- |
| `crudSearchSortingAndTags` | Resource create/read/update/delete, tag uniqueness, tag replacement, keyword/tag search and sort |
| `notesTasksAnalyticsAndFiles` | Notes, priority task queue, database-derived analytics, CSV/TXT export, CSV import, FileReader/FileWriter and byte copy |
| `concurrencyLabAndAuthentication` | Synchronized counter reaches 1,000, producer–consumer order, Callable/Future squares, thread lifecycle demo, demo login/logout |
| `httpLoginCrudAndStaticAssets` | Local HTTP server, landing HTML, bundled Three.js asset, login, note creation and search through JSON API |

`node --check src/main/resources/web/app.js` checks frontend JavaScript syntax. `./mvnw package` builds the runnable JAR. The project was developed and tested on JDK 26 with compiler target 21; the expected student setup is JDK 21.

Final local build evidence (9 December 2026): `./mvnw clean package` exited 0; Surefire reported **4 tests, 0 failures, 0 errors, 0 skipped**. `node --check` exited 0. The ZIP passed `unzip -t` with no errors.

## Manual browser checklist

1. Open the landing page and move the pointer: particles should scatter around the pointer; the sphere remains if WebGL is unavailable.
2. Sign in with the demo account; open every sidebar page.
3. Add a subject, category and collection. Add a resource with tags and progress; search it, filter by type/favorite, sort and toggle grid/list.
4. Add/pin a note. Create a task with deadline and mark it complete.
5. Add/flip a flashcard. Answer a quiz question and check the score.
6. Export CSV/TXT, import a CSV, and check analytics/activity update.
7. Run each Concepts Lab demo. Resize to mobile width and open/close the menu.
8. Restart the server and confirm MySQL records remain.

## Live verification and limits

The automated tests exercise the SQL and API through H2 MySQL mode. I also executed `database.sql` against an isolated temporary MySQL 26.10 instance, verified all 14 tables and sample rows, ran the packaged JAR, and exercised the live JDBC-backed API: login, CRUD for resources/notes/tasks/subjects/categories/collections/flashcards/quiz questions, tag search, quiz scoring, priority queue, analytics, CSV import/export, TXT export and all eight Concepts Lab endpoints. The production target is MySQL 8; MySQL 8 itself was not installed in the task environment, so compatibility should still be confirmed on your machine. Browser checks covered the landing page, all workspace pages, editor, 3D scene and desktop/mobile layouts. WebGL frame rate depends on the student's graphics hardware.

### Editorial redesign verification (9 December 2026)

The rebuilt JAR served the updated landing page and stylesheet. In the browser, I checked the desktop hero, login entry from **Explore Library**, every workspace destination, the library and dashboard, a note editor, note search, and a live Collections Lab result. At 390 px mobile width, I checked the dashboard, library, notes, hero, and the opening and closing mobile navigation. I corrected the long library heading after this check. The Three.js field was visible behind the landing hero. `./mvnw clean package` passed all four JUnit tests; `node --check src/main/resources/web/app.js` passed. These browser checks are representative flows, not automated end to end coverage of every button on every device.

The direct `file://` preview uses relative stylesheet paths and a launch prompt. The application module loads only over HTTP, where Java API routes are available. The HTTP integration test checks that the editorial stylesheet is served and the preview prompt is present. Browser automation could not inspect the direct `file://` page because its URL policy permits only HTTP and HTTPS pages.
