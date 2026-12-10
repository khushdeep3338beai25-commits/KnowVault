# KnowVault viva questions and simple answers

1. **What is KnowVault?** A local learning manager for resources, notes, tasks, flashcards and quizzes.
2. **What is the main technology stack?** Java 21, JDBC, MySQL, HTML, CSS, JavaScript and Three.js.
3. **Why use JDBC?** It lets Java send SQL to MySQL and map the returned rows to data.
4. **What does Maven do?** It downloads dependencies, compiles the project, runs tests and creates a JAR.
5. **Where does the app start?** `App.main()` reads configuration, connects to MySQL and starts the local HTTP server.
6. **What is a class?** A blueprint for objects; `Resource` is a class for saved learning material.
7. **What is an object?** An instance of a class, such as one `Resource` with a title and URL.
8. **What is a constructor?** Code that initializes a new object. `Resource` uses one to set its fields.
9. **What is encapsulation?** Keeping fields private and exposing controlled methods like `title()`.
10. **Where is inheritance used?** `Resource` and `Note` extend `KnowledgeItem`.
11. **What is abstraction?** Showing important behavior while hiding details. `KnowledgeItem.summary()` is abstract.
12. **What is polymorphism?** Different subclasses respond to `summary()` in their own way.
13. **Where is an interface used?** `Identifiable` defines `id()` and `GenericRepository<T>` defines CRUD methods.
14. **Why use `this`?** It distinguishes an object's field from a constructor parameter with the same name.
15. **Why is `String` immutable?** Its value cannot change; operations return a new string.
16. **Why use `StringBuilder`?** It efficiently builds SQL and CSV text by appending characters.
17. **Why use `StringBuffer`?** It is synchronized; the Lab builds a thread trace with it.
18. **What is a wrapper class?** An object form of a primitive, such as `Integer` for `int`.
19. **What is a checked exception?** One Java requires us to handle or declare, such as `SQLException`.
20. **What is a custom exception here?** `ValidationException`, used for invalid inputs and routes.
21. **Why use `finally` in a transaction?** To restore auto-commit after success or failure.
22. **Why use an ArrayList?** It stores an ordered, resizable list of resources or results.
23. **Why use a HashSet?** It removes duplicate tag names or titles.
24. **HashMap vs TreeMap?** HashMap finds values quickly by key; TreeMap keeps keys sorted.
25. **Why use LinkedHashMap?** It preserves insertion order for records and report fields.
26. **Why use a PriorityQueue?** It returns the highest-priority study task first.
27. **What are Iterator and ListIterator?** Tools for walking through a collection; ListIterator can move backward.
28. **Comparable vs Comparator?** Comparable defines a natural order; Comparator defines a separate chosen order.
29. **What does `Thread.start()` do?** It asks the JVM to create a new execution path and call `run()` there.
30. **What happens if we call `run()` directly?** It runs on the current thread, so there is no new thread.
31. **Why use `join()`?** To wait until a worker thread finishes before reading the result.
32. **What does `interrupt()` do?** It requests that a thread stop waiting or handle cancellation.
33. **What is a race condition?** Two threads read/write shared state in an unsafe order and lose updates.
34. **How is the safe counter fixed?** A synchronized method protects increments so only one thread updates at a time.
35. **Why use `wait()` and `notifyAll()`?** A producer/consumer waits when a bounded queue cannot proceed and wakes when its state changes.
36. **What is ExecutorService?** A managed worker pool for running background tasks.
37. **What are Callable and Future?** Callable returns a value; Future lets the caller wait for it.
38. **What is a PreparedStatement?** SQL with placeholders whose values are bound separately and safely.
39. **What is a transaction?** A group of SQL changes that either all commit or all roll back.
40. **Why use try-with-resources?** It closes connections, statements, result sets and files automatically.
41. **What is ResultSet?** The cursor over rows returned by a SELECT query.
42. **What is ResultSetMetaData?** Information about returned columns, such as their count and names.
43. **What does a Stream filter do?** It keeps only records matching a condition.
44. **What does `groupingBy()` do?** It groups records by a key, such as resource type.
45. **Why use generics?** `IdIndex<T>` and `GenericRepository<T>` work safely with different item types.
46. **What is Optional?** A wrapper indicating that a searched-for item may be absent.
47. **How is CSV imported?** `FileService` reads rows, parses quoted fields and creates database records.
48. **Where do dashboard numbers come from?** `AnalyticsService` queries live MySQL data and computes counts and averages.
49. **How is the 3D effect made?** Three.js renders thousands of moving points on a WebGL canvas and moves them around the pointer.
50. **What happens when the server restarts?** The session token expires, but study data remains in MySQL.

## Suggested two-minute demonstration

Sign in, add a subject, add a tagged resource, search for its tag, create a high-priority task, answer a quiz question, show the updated analytics, then run the synchronization and JDBC Lab panels. In code, show `KnowledgeItem`, `JdbcDao.create()` and `LabService.sync()`.
