# Programming in Java syllabus mapping

This mapping follows the supplied *Programming in Java Course Handout* (course code 25CSE0202, July–December 2026). The handout's theory plan lists core Java and OOP first, Collections next, concurrency, JDBC, then lambdas/streams/generics/files and the guided project. The optional “virtual threads” reading is beyond the required syllabus and is not used here.

| CLO | Course area | Working project feature | Main code to show in viva |
| --- | --- | --- | --- |
| CLO01 | OOP, strings, exceptions | Resource and Note models; validated forms and DAO inputs | `model/KnowledgeItem.java`, `model/Resource.java`, `model/Note.java`, `exception/ValidationException.java`, `repository/JdbcDao.java` |
| CLO02 | Collections Framework | Library indexes, ordered/sorted views, tag uniqueness, task priority queue | `service/LabService.java` → `collections()`, `service/StudyService.java`, `util/IdIndex.java` |
| CLO03 | Threads and concurrency | Live Concepts Lab simulations, worker pool, scheduled reminders | `service/LabService.java` → `threads()`, `sync()`, `producer()`, `executor()`; `App.java` |
| CLO04 | JDBC, streams, generics, files | Persistent CRUD, analytics, CSV import/export | `database/Database.java`, `repository/JdbcDao.java`, `service/AnalyticsService.java`, `service/FileService.java`, `util/IdIndex.java` |
| CLO05 | Guided project | Integrated learning app, testing, documentation, live demo | `App.java`, frontend `web/app.js`, `database.sql`, `KnowVaultTest.java` |

## Specific concepts and where they are used

| Concept | Working use |
| --- | --- |
| Classes, objects, constructors, encapsulation | `KnowledgeItem` private fields and constructors; `Database` and services |
| Inheritance, abstraction, polymorphism, interfaces | `Resource` and `Note` extend abstract `KnowledgeItem`; `Identifiable` and `GenericRepository<T>` interfaces |
| `this`, `static` | constructors throughout models/services; static `TableSpec.of()` and field registry |
| `String`, `StringBuilder`, `StringBuffer`, wrappers | titles/search, SQL builder and CSV parser, synchronized thread trace, numeric progress/priority conversions |
| Multi-dimensional arrays | `AnalyticsService.activityHeatmap()` uses `int[7][2]` for weekday/action counts |
| Checked/unchecked exceptions, try/catch/finally, throw/throws | SQL and file methods declare checked errors; `ValidationException` is unchecked; transactions roll back in catch and reset auto-commit in finally |
| `ArrayList`, `LinkedList`, `HashSet`, `LinkedHashSet`, `TreeSet` | `LabService.collections()` processes real resources and tags |
| `HashMap`, `LinkedHashMap`, `TreeMap` | ID lookup, ordered reports and alphabetic title map |
| `Queue`, `Deque`, `PriorityQueue` | FIFO/recent demonstrations; `StudyService.priorityQueue()` orders real study tasks |
| `Iterator`, `ListIterator`, `Comparable`, `Comparator`, `Collections.sort()` | `LabService.collections()` traverses and sorts live knowledge items |
| `Thread`, `Runnable`, `start/run/sleep/join/interrupt/getState`, daemon and priority | `LabService.threads()`; `App.java` daemon scheduler |
| Race condition, synchronized method/block | `LabService.sync()` compares unsafe increments with `Counter.increment()` and its synchronized read block |
| `wait`, `notify`, `notifyAll` | `LabService.Buffer` guarded producer–consumer queue |
| ExecutorService, Callable, Future, ScheduledExecutorService | `LabService.executor()` and `App.java` request pool/deadline reminders |
| DriverManager, Connection, Statement, PreparedStatement, ResultSet | `Database.connect()/metadata()` and `JdbcDao` |
| ResultSetMetaData and DatabaseMetaData | `JdbcDao.row()` and `Database.metadata()` exposed in JDBC Lab |
| Transactions, commit, rollback, SQLException | `JdbcDao.create()/update()` including tag links |
| Lambdas, method references, Predicate, Function, Consumer, Supplier | `AnalyticsService` reports and heatmap; `StudyService` comparator |
| Streams filter/map/sorted/distinct/limit/skip/count/min/max/reduce/findFirst | `AnalyticsService.streamLab()` on current resource data |
| `Collectors` groupingBy/partitioningBy/summarizingDouble | `AnalyticsService.report()` charts and summaries |
| Generics, Optional, Date-Time | `GenericRepository<T>`, `IdIndex<T>`, optional lookup, `LocalDateTime` reminders |
| FileReader, FileWriter, BufferedReader, BufferedWriter, byte streams, try-with-resources | `FileService` CSV/text import/export and save/copy methods |

## Simple walkthrough order

1. `database.sql`: explain tables and foreign keys.
2. `KnowledgeItem.java`, `Resource.java`, `Note.java`: explain OOP.
3. `JdbcDao.java`: explain prepared statements, transaction and tags.
4. `StudyService.java`: explain the priority queue.
5. `AnalyticsService.java`: explain streams and charts.
6. `LabService.java`: run concurrency and collections examples.
7. `App.java`: show routes and executor pool; then demo in the browser.

**Lecture 1–14 note:** In the handout, lectures 1–14 cover OOP, strings/wrappers/exceptions, Collections, and thread lifecycle/synchronization. Producer–consumer, JDBC and later topics are after lecture 14. For a viva limited to lectures 1–14, focus on steps 2, 4 and the `collections()`, `threads()` and `sync()` Lab methods.
