# Senior Java Developer Comeback — Revision Index

**Repository:** `java-senior-comeback-6-weeks`  
**Java:** JDK 21  
**Roadmap:** 6 weeks / 42 learning milestones
**Current milestone:** Day 11 — Advanced Mockito (implementation and regression verified; Git finalization pending)
**Next milestone:** Day 11 Git finalization, then Day 12 — Testcontainers

## Week 1 — Core Java and Modern Java

| Day | Topics | Status | Commit |
|---|---|---|---|
| 1 | OOP, Collections, List, Set, Map, Queue concepts | Completed; queue hands-on addressed in Day 7 | — |
| 2 | Streams, Collectors, Optional | Completed | — |
| 3 | Records, Sealed Classes, Pattern Matching, Switch Expressions | Completed | `63a67c9` |
| 4 | Concurrency, Executors, CompletableFuture, ForkJoinPool, Virtual Threads | Completed | `a52f2ae` |
| 5 | JPMS, Reflection, ServiceLoader, SPI | Completed | `31c8ad0` |
| 6 | Maven, Dependencies, Build Lifecycle, Plugins | Completed early (original Day 8) | `851bebb` |
| 7 | Queue gap closure, concurrent order-processing mini-project, Week 1 audit | Coding, manual tests, final commit and conceptual audit completed | `ab48c73` |

## Revision Topics

### Day 1 — OOP and Collections

- Classes, objects, inheritance, encapsulation, abstraction, polymorphism
- `equals()`, `hashCode()`, `Comparator`, `Comparable`
- List, Set, Map and their implementations
- HashMap, TreeMap and TreeSet internals
- **Queue, PriorityQueue and Deque hands-on:** completed during Day 7

### Day 2 — Streams and Optional

- Stream operations and pipelines
- Filtering, mapping, `flatMap`
- Collectors, `groupingBy`, `toMap`
- Optional and null-handling practices

### Day 3 — Modern Java

- Records and immutability
- Sealed classes
- Pattern matching
- Switch expressions
- Local variable type inference
- Practical order-processing examples

**Commit:** `63a67c9`

### Day 4 — Concurrency

- Threads, synchronization and `volatile`
- `AtomicInteger`, CAS and ABA
- `ExecutorService`, `Callable`, `Future`
- `CompletableFuture`
- Locks, deadlocks and interruption
- `BlockingQueue` and concurrent collections
- `ForkJoinPool` and work stealing
- Virtual threads, pinning and semaphores
- **Revisit:** Virtual threads with Spring Boot, HikariCP and load testing

**Commit:** `a52f2ae`

### Day 5 — JPMS

**Project:** `week-01-core-java/day-05-jpms/`

- Maven multi-module architecture
- `module-info.java`
- `requires` and `requires transitive`
- `exports`, `opens` and reflection
- `ServiceLoader`, `uses` and `provides`
- `PaymentProvider` SPI
- `PaymentProviderSelector` and provider caching
- Unmodifiable maps versus thread safety

**Commit:** `31c8ad0`

### Day 6 — Maven Build Engineering

**Project:** `week-01-core-java/day-06-maven/`  
**Status:** Completed — build verified, committed and pushed.

**Modules:**
- `order-common` — Shared `Order` record
- `order-service` — Business logic depending on `order-common`
- `order-app` — Executable application depending on `order-service`

**Concepts covered:**
- Maven coordinates, POM structure and build lifecycle
- Dependency scopes, transitive dependencies and conflict resolution
- Parent POM inheritance versus module aggregation
- `dependencyManagement` versus `pluginManagement`
- Effective POM and dependency troubleshooting
- Maven reactor commands: `-pl`, `-am`, `-amd`
- Maven Compiler, Surefire, Failsafe, Enforcer and Shade plugins
- SNAPSHOT versions, repositories and deployment concepts
- JAR/WAR packaging, manifests and Java compatibility

**Hands-on completed:**
- [x] Created a three-module Maven project
- [x] Configured parent and child POMs
- [x] Centralized dependency versions
- [x] Inspected Effective POM
- [x] Practised Maven reactor commands
- [x] Created executable shaded JAR
- [x] Inspected JAR contents and manifest
- [x] Ran application successfully using `java -jar`
- [x] Verified `mvn clean verify`
- [x] Updated `.gitignore` to exclude `dependency-reduced-pom.xml`
- [x] Committed and pushed Day 6

**Maven revision commands** (run from `day-06-maven`):

```bash
mvn clean verify
mvn help:effective-pom -pl order-service -Doutput=effective-pom.xml
mvn clean package -pl order-common
mvn clean package -pl order-app -am
mvn clean package -pl order-common -amd
java -jar order-app/target/order-app-1.0-SNAPSHOT.jar
```

**Important interview points:**
- `<parent>` provides inheritance; `<modules>` provides aggregation.
- `dependencyManagement` manages versions without declaring dependencies.
- `pluginManagement` provides plugin configuration without activating plugins.
- Maven reactor resolves sibling module dependencies in build order.
- Shade bundles application dependencies into a single JAR and can configure its main class.
- A successful Maven build doesn't automatically guarantee production runtime compatibility.

**Outstanding revision:**
- Hands-on dependency conflict troubleshooting
- Advanced Shade configurations, if required later

**Git commit:** `851bebb`  
**Revision status:** Completed; revisit during Week 6.

## Day 7 — Week 1 Review: Queues and Concurrency

**Project:** `week-01-core-java/day-07-week1-review/`  
**Status:** Queue exercises and integrated mini-project manually verified, committed and pushed; Week 1 conceptual audit completed.

### Milestone 1 — CircularQueue

**Commit:** `9cd7f68`

**Files:**
- `src/main/java/com/tranquilonjoe/day07/CircularQueue.java`
- `src/main/java/com/tranquilonjoe/day07/CircularQueueDemo.java`

Paths in this Day 7 section are relative to the Day 7 project directory.

**Concepts:**
- Fixed-capacity circular array implementation
- Head, tail, size, and capacity management
- FIFO operations: `offer()`, `poll()`, `peek()`
- Wraparound using modulo arithmetic
- Full and empty queue handling
- Input validation and boundary testing

**Revision points:**
- Explain circular queues and why wraparound is needed.
- Explain time complexity of queue operations.
- Trace head and tail movement manually.

### Milestone 2 — PriorityQueue and Deque

**Commit:** `06bfc81`

**Files:**
- `src/main/java/com/tranquilonjoe/day07/PriorityQueueDemo.java`
- `src/main/java/com/tranquilonjoe/day07/Order.java`
- `src/main/java/com/tranquilonjoe/day07/OrderPriorityQueueDemo.java`
- `src/main/java/com/tranquilonjoe/day07/DequeDemo.java`

**Concepts:**
- Min-heap and max-heap ordering
- PriorityQueue insertion and removal complexity
- Custom comparators with multiple sorting criteria
- Priority ordering with FIFO tie-breaking
- Priority starvation
- Deque operations for FIFO and LIFO
- ArrayDeque versus LinkedList
- Thread-safety limitations of PriorityQueue and ArrayDeque

**Revision points:**
- Explain why PriorityQueue iteration is not sorted.
- Explain heap insertion and removal.
- Explain comparator chaining and `reversed()`.
- Compare Queue, Deque, and PriorityQueue.

### Milestone 3 — BlockingQueue and Graceful Shutdown

**Commit:** `61a5cf3`

**Files:**
- `src/main/java/com/tranquilonjoe/day07/BlockingQueueDemo.java`
- `src/main/java/com/tranquilonjoe/day07/BlockingQueueEmptyDemo.java`
- `src/main/java/com/tranquilonjoe/day07/BlockingQueueTimeoutDemo.java`
- `src/main/java/com/tranquilonjoe/day07/MultiProducerConsumerDemo.java`

**Concepts:**
- Bounded `BlockingQueue`
- `put()` and `take()` blocking behavior
- Timed `offer()` and `poll()`
- Timeout measurement using `System.nanoTime()`
- Multiple producers and consumers
- FIFO dequeue order versus processing completion order
- Thread coordination with `start()` and `join()`
- Poison-pill shutdown mechanism
- Interruption handling
- Deadlock risks with bounded queues

**Revision points:**
- Explain how ArrayBlockingQueue coordinates producers and consumers.
- Compare blocking, non-blocking, and timed queue operations.
- Explain why a timed offer can return before its timeout.
- Explain why consumers must start before joining producers in a bounded-queue scenario.
- Explain why shutdown signals should be submitted after producers finish.
- Explain why one poison pill per surviving consumer is needed in this design.

### Milestone 4 — Java 21 Integrated Order-Processing Mini-Project

**Commit:** `ab48c73`

**Package:** `com.tranquilonjoe.day07.orderprocessing`

**Files:**
- `Order.java` — validated mutable order model and status transitions
- `OrderStatus.java` — `NEW`, `PROCESSING`, `COMPLETED`, `FAILED`
- `OrderService.java` — registration, lookup with `Optional`, and retrieval
- `OrderTask.java` — sealed interface with `Process` and `Shutdown` records
- `OrderProcessor.java` — bounded queue, workers, failure handling, interruption, deduplication
- `OrderProcessingApplication.java` — normal producer/two-worker application
- `OrderProcessingInterruptionDemo.java` — deterministic interruption and surviving-worker demo

**Concepts and implementation:**
- [x] Input validation and explicit order-state transitions
- [x] Map-based order registration and `Optional` lookup
- [x] Java 21 sealed types, records, and pattern-matching switch
- [x] `ArrayBlockingQueue` producer-consumer processing with two workers
- [x] Per-order runtime failure isolation
- [x] Poison-pill shutdown after task submission
- [x] Deterministic `CountDownLatch` coordination
- [x] Interruption propagation, failed-order marking, and worker termination
- [x] `join()` for worker completion and visibility
- [x] Concurrent submitted-ID set for atomic duplicate-submission rejection
- [x] Cleanup of reserved ID if `queue.put()` is interrupted
- [x] Manual output verification for normal and interruption demos
- [x] Final Git commit and push (`ab48c73`)

**Verified scenarios (console output):**

1. **Normal application:** Eight orders submitted. Orders 100, 101, 103, 104, 106, 107, and 108 completed. Order 105 failed as designed with a simulated payment-processing exception. Both workers received shutdown messages. Exit code 0.
2. **Interruption demo:** Worker 1 was interrupted while blocked on a test latch during Order 100. Order 100 became `FAILED`. Worker 2 completed Orders 101 and 102, consumed its shutdown message, and exited. Exit code 0.
3. **Duplicate submission:** A second submission of Order 101 was rejected with `Order already submitted: 101`, including while Worker 2 was processing its first submission.

**Important revision/interview points:**
- Atomic `queue.take()` removes one queue entry; it does not make referenced objects thread-safe.
- Two distinct processing tasks can reference the same mutable Order object.
- `ConcurrentHashMap.newKeySet().add(id)` atomically reserves a submission ID.
- `queue.contains()` is not sufficient for deduplication: an order may already be in progress, and check-then-submit can race.
- Poison pills are application messages, not `Thread.interrupt()` calls.
- FIFO dequeue order does not guarantee the order in which different workers finish processing.
- `CountDownLatch` counts signals, not worker identities; its `await()` is interruptible.
- An interrupted worker can terminate while another worker continues.
- `join()` waits for thread termination and establishes visibility of actions performed by the joined thread.
- Current demo assumes exclusive worker ownership of each accepted Order. Submitted-ID deduplication alone does not make arbitrary concurrent mutations of Order thread-safe.

**Known scope limits (not Day 7 blockers):**
- No persistent order storage, retries, or crash recovery.
- No general worker-pool lifecycle or shutdown-state enforcement.
- `OrderProcessor` includes a thread-name-specific latch hook for the interruption demonstration; it is not production-grade coordination design.
- Runtime verification is manual, not an automated JUnit test suite.

### Day 7 — Collections and Data Structures Review

- [x] Queue interface and FIFO behaviour
- [x] ArrayDeque as a Queue
- [x] PriorityQueue and comparator-based ordering
- [x] Deque operations (both ends)
- [x] ArrayDeque versus LinkedList
- [x] BlockingQueue versus ordinary Queue
- [x] Time complexity and performance tradeoffs
- [x] Practical scenarios: task processing, priority scheduling and bounded producer-consumer systems

### Original Week 1 Integrated Mini-Project Coverage

The completed Day 7 project intentionally focuses on queues, worker coordination, failure handling, and Java 21 task modeling. The original broader integration checklist remains visible for an honest coverage audit.

- [x] Records for immutable task data (`OrderTask` records; the Order entity itself is mutable)
- [x] Collections for order storage and processing
- [ ] Streams for filtering, grouping and aggregation **within the integrated mini-project**
- [x] Optional for missing-value handling (`OrderService`)
- [x] Pattern matching and switch expressions
- [ ] ExecutorService or CompletableFuture **within the integrated mini-project** (covered separately on Day 4)
- [x] Appropriate exception handling and input validation
- [x] Practical manual tests and output verification
- [x] Final Git commit and push (`ab48c73`)

### Original Week 1 Coverage Audit — Conceptual Review Completed

- [ ] Dedicated OOP principles and polymorphism review — follow-up
- [x] Review List, Set, Map and Queue
- [x] Review Streams and functional programming
- [x] Review Optional and null-handling practices
- [x] Review `var`, records, sealed classes and text blocks
- [x] Review pattern matching and switch expressions
- [x] Review Java modules (JPMS)
- [x] Review Thread, Runnable, ExecutorService and CompletableFuture
- [ ] Systematic Java 17/20 feature inventory in the context of JDK 21 — follow-up
- [x] Document outstanding questions and gaps

These audit boxes are not claims that topics were never studied; they track the separate final review.

### Day 7 Finalization

- [x] Explain core queue/concurrency concepts and tradeoffs during implementation
- [x] Verify integrated project output manually
- [x] Record final commit hash and push (`ab48c73`)
- [x] Complete Week 1 conceptual coverage audit
- [x] Confirm readiness for Week 2 (targeted revisions tracked)

**Git commit:** `ab48c73`  
**Revision status:** Coding, manual verification, commit and conceptual audit completed; targeted revisions remain open.  
**Next milestone:** Day 9 — Gradle and Kotlin DSL.

## Week 1 — Final Conceptual Audit and Targeted Revisions

**Audit recorded:** 4 November 2026  
**Status:** Conceptual questions for Days 1–7 completed; targeted follow-ups remain.  
**Integrated project commit:** `ab48c73`  
**Next:** Day 9 — Gradle with Kotlin DSL.

### Outstanding Revision Checklist

- [ ] Atomic operations versus check-then-act races; `ConcurrentHashMap.newKeySet().add(id)` and rollback if `queue.put()` is interrupted.
- [ ] `ConcurrentHashMap` map safety versus thread safety of mutable objects stored as values.
- [ ] `volatile` visibility versus atomic state changes with CAS.
- [ ] Bounded queues, backpressure, producer overload and unbounded queue memory risks.
- [ ] `InterruptedException`, restoring interrupt status and exiting worker loops without busy exception loops.
- [ ] `CountDownLatch` versus `Thread.join()` and `countDown()` in `finally`.
- [ ] Maven compiler `<release>` versus `<source>` / `<target>` and API compatibility; dependency test scope.
- [ ] JPMS `opens` versus `exports`, reflection, module path versus classpath.
- [ ] Streams `Collectors.toMap()` duplicate-key merge semantics.
- [ ] `TreeSet` comparator consistency with `equals()`.
- [ ] Records with mutable components and defensive copies.
- [ ] Dedicated OOP inheritance and polymorphism review.
- [ ] Systematic Java 17/20 feature inventory against the original syllabus.

### Explicitly Deferred Day 7 Scope

The Day 7 integrated project is complete within its agreed queue/concurrency scope. The following are **not implemented in that project** and are not blockers for Day 9:

- Streams filtering, grouping and aggregation inside the integrated project (studied separately on Day 2).
- ExecutorService/CompletableFuture inside the integrated project (studied separately on Day 4).
- Automated JUnit suite, persistence, retries, crash recovery and production worker lifecycle.

The Week 1 conceptual audit does not imply that every optional hands-on extension was completed. No Day 7 expansion is required now.

## Day 9 — Gradle with Kotlin DSL

**Project:** `week-02-build-testing/day-09-gradle/`  
**Java:** JDK 21  
**Gradle:** 9.6.0 (Gradle Wrapper)  
**Build language:** Kotlin DSL (`.gradle.kts`)  
**Status:** Hands-on implementation and build verification completed; Git commit and push pending.

### Architecture and Source Paths

| Project | Plugin | Responsibility |
|---|---|---|
| Root | `base` | Build coordination and custom task exercises |
| `order-api` | `java-library` | Shared `Order` record |
| `order-service` | `java-library` | Order creation and validation |
| `order-app` | `application` | Entry point, Jackson JSON serialization and distribution packaging |

**Gradle configuration:** `settings.gradle.kts`, root `build.gradle.kts`, `gradle.properties`, each module's `build.gradle.kts`, `gradlew`, `gradlew.bat`, and `gradle/wrapper/`.

**Java files:**
- `order-api/src/main/java/com/tranquilonjoe/day09/Order.java`
- `order-service/src/main/java/com/tranquilonjoe/day09/OrderService.java`
- `order-app/src/main/java/com/tranquilonjoe/day09/OrderApplication.java`

All paths above are relative to the Day 9 project directory.

### Concepts and Exercises Completed

- [x] Gradle versus Maven; Groovy DSL versus Kotlin DSL; Gradle Wrapper
- [x] Initialization, configuration and execution phases
- [x] Plugins, Java 21 toolchains, repositories and dependency configurations
- [x] `tasks.register`, `doFirst`, `doLast`, lazy versus eager task creation
- [x] Task relationships: `dependsOn`, `mustRunAfter`, `finalizedBy`; failure/finalizer demonstration
- [x] Configuration cache versus build cache; `org.gradle.caching=true`
- [x] Up-to-date checks, incremental compilation and `FROM-CACHE` restoration
- [x] Converted original single-module app to three Gradle subprojects
- [x] Demonstrated `implementation` versus `api` visibility with a real compile failure and fix
- [x] Inspected `:order-app:dependencies --configuration runtimeClasspath`
- [x] Ran the app through Gradle and through an installed launcher without Gradle
- [x] Built and inspected the application ZIP distribution and its dependency JARs
- [x] Changed root from `application` to `base` while preserving three custom tasks
- [x] Verified full multi-project build with no root Java/application packaging tasks
- [x] Removed the unused root `src` directory after checking for files
- [x] Updated repository `.gitignore` to exclude `.gradle/` and `build/`
- [x] Verified Git still sees wrapper, Kotlin DSL files and Java source
- [ ] Commit and push Day 9
- [ ] Record actual Day 9 commit hash

### Verified Results

Full build from `day-09-gradle/`:

```bash
./gradlew build --console=plain
```

Observed: `BUILD SUCCESSFUL in 7s`, `9 actionable tasks: 9 up-to-date`. Root executed `:assemble`, `:check`, `:build` lifecycle tasks; module builds succeeded. No root `:compileJava`, `:jar`, `:startScripts`, `:distZip` tasks after cleanup.

**Application:** `./gradlew :order-app:run` succeeded and printed serialized JSON.

**Distribution:** `./gradlew :order-app:installDist` produced an executable launcher at `order-app/build/install/order-app/bin/order-app`, which ran successfully without Gradle. `./gradlew :order-app:distZip` produced `order-app/build/distributions/order-app.zip`, containing launch scripts, module JARs and Jackson JARs.

**Cache experiment:** Source Version A was `UP-TO-DATE`; a change to Version B caused incremental compilation and caching; reverting to A produced `FROM-CACHE`. Cleaning the application module's compilation outputs also allowed a cache hit. Distinguish existing valid outputs (`UP-TO-DATE`), restored outputs (`FROM-CACHE`), and recompilation of affected classes (incremental compilation).

**Dependency experiment:** `order-service` initially used `implementation(project(":order-api"))`. Because its public API exposed `Order`, downstream `order-app` compilation failed. Switching to `api(project(":order-api"))` fixed the compile classpath. `api` is for dependencies exposed in a library's public API; `implementation` is for internal dependencies.

### Revision Commands

```bash
./gradlew tasks
./gradlew build --console=plain
./gradlew :order-api:build
./gradlew :order-service:build
./gradlew :order-app:build
./gradlew :order-app:dependencies --configuration runtimeClasspath
./gradlew :order-app:run
./gradlew :order-app:installDist
./gradlew :order-app:distZip
./gradlew printBuildInfo
./gradlew prepareDeployment
./gradlew build --configuration-cache
./gradlew :order-app:compileJava --info --console=plain
```

### Interview and Production Revision Points

- Gradle executes a task graph, unlike Maven's fixed lifecycle phases.
- `settings.gradle.kts` declares project structure; project `build.gradle.kts` configures build behavior.
- Gradle Wrapper selects the Gradle distribution; Java toolchains configure Java used by applicable tasks.
- `dependsOn` introduces a dependency; `mustRunAfter` only orders tasks if both execute; `finalizedBy` registers cleanup/finalization.
- Configuration cache reuses configuration state; build cache reuses task outputs.
- `UP-TO-DATE` and `FROM-CACHE` represent different reasons a task did not execute its actions.
- `api` versus `implementation` controls downstream compile-time visibility.
- A successful compile alone does not prove runtime correctness.
- Thin JARs generally exclude third-party dependency JARs; an application distribution packages a launcher and runtime libraries; a fat JAR bundles dependencies into one archive.
- The root `base` plugin supplies lifecycle tasks without compiling Java at root.
- Ignore generated `.gradle/` and `build/` directories, but commit Gradle Wrapper scripts, properties and JAR.

### Deferred/Follow-up Work

- [ ] Explore custom cacheable task inputs/outputs and configuration-cache-safe task implementation.
- [ ] Compare Gradle platforms, version catalogs, dependency constraints and locking with Maven dependency management.
- [ ] Review Spring Boot executable JAR packaging later in the roadmap.
- [ ] Complete Day 9 Git commit/push and record its real hash.

**Git commit:** Pending.  
**Revision status:** Implementation and build verification completed; Git finalization pending.  
**Next milestone:** Day 10 — JUnit 5 and parameterized testing.

## Day 10 — JUnit 5, Mockito and SOLID

**Project:** `week-02-build-testing/day-10-junit5/`
**Java:** JDK 21
**Gradle:** 9.6.0 (Gradle Wrapper, Kotlin DSL)
**Status:** Completed, committed and pushed; 25 test invocations passed with zero failures.
**Verification:** Gradle HTML test report checked on 15 November 2026.

### Source Files

- `src/main/java/com/tranquilonjoe/day10/OrderService.java` — order total/validation logic plus payment delegation.
- `src/main/java/com/tranquilonjoe/day10/PaymentGateway.java` — mockable payment dependency interface.
- `src/test/java/com/tranquilonjoe/day10/OrderServiceTest.java` — JUnit 5 exercises (20 test invocations).
- `src/test/java/com/tranquilonjoe/day10/OrderServiceMockitoTest.java` — Mockito exercises (5 test methods).
- `build.gradle.kts` — JUnit Jupiter and Mockito test dependencies.

All paths above are relative to the Day 10 project directory.

### JUnit 5 Concepts and Exercises

- [x] `@Test`, assertion methods and exception assertions (`assertThrows`).
- [x] Test lifecycle methods and annotations, including setup/teardown behaviour.
- [x] Parameterized tests with `@ValueSource`, `@CsvSource` and `@MethodSource`.
- [x] Grouped assertions with `assertAll` and time limits with `assertTimeout`.
- [x] `@Nested`, `@DisplayName`, `@Tag` and `@Disabled` experiments.
- [x] Gradle test execution and HTML report inspection.
- [x] Explored deliberately failing/disabled tests, then restored a green suite.

### Mockito Concepts and Exercises

- [x] `mock()` and `@Mock`; Mockito's unstubbed return values, including `void`.
- [x] `@ExtendWith(MockitoExtension.class)` and `@InjectMocks` constructor injection.
- [x] Real system under test versus mocked dependency; test isolation.
- [x] `when(...).thenReturn(...)` for successful and declined payments.
- [x] `thenThrow(...)` and `assertThrows(...)` for propagated gateway exceptions.
- [x] `verify(...)`, `times(1)`, `never()`, `anyDouble()` and `verifyNoInteractions(...)`.
- [x] `ArgumentCaptor<Double>` to inspect the amount passed to the gateway.
- [x] Conceptually compared `@Spy` with `@Mock`, and `when().thenReturn()` with `doReturn().when()` for spies.
- [x] Conceptually covered `doNothing()` and `doThrow()` for void methods.

### SOLID Design Principles — Conceptual Review

- [x] SRP — separate independently changing responsibilities.
- [x] OCP — extend payment processing without unnecessarily modifying clients; discussed switch versus registry-backed factory.
- [x] LSP — implementations must honour their abstraction's behavioural contract.
- [x] ISP — separate payment and refund capabilities rather than forcing unsupported methods.
- [x] DIP — service depends on a `PaymentGateway`/repository abstraction rather than a concrete implementation.
- [x] Differentiated dependency inversion from dependency injection.

### Verified Test Results

| Test class | Test invocations | Failures |
|---|---:|---:|
| `OrderServiceTest` | 20 | 0 |
| `OrderServiceMockitoTest` | 5 | 0 |
| **Total** | **25** | **0** |

Test reports showed **100% success**. Verified command (from `day-10-junit5/`):

```bash
./gradlew test
```

HTML report: `build/reports/tests/test/index.html` (generated output, not committed).

### Important Interview and Revision Points

- A unit test executes the real business logic and substitutes external dependencies with mocks.
- `@InjectMocks` creates/injects a real object; it does not mock the class under test.
- Mockito's unstubbed primitive `boolean` result is `false`; an unstubbed `void` method does nothing.
- Stubbing controls a dependency's response; assertions check the result; verification checks recorded interactions.
- `verify(gateway, never()).charge(anyDouble())` rejects charge calls, while `verifyNoInteractions(gateway)` rejects all mock interactions.
- A passing `assertThrows` alone doesn't prove that the gateway was never contacted before the exception.
- Spy methods are real by default; `doReturn().when()` avoids executing a spy method during stubbing.
- Argument capture can detect incorrect values sent downstream even when a stubbed gateway returns success.
- A gateway timeout doesn't prove a payment failed; real systems require idempotency/reconciliation strategies.
- The temporary no-argument `OrderService` constructor permits a null gateway to preserve older tests; revisit a required-dependency design during the Spring Boot module.

### Remaining Work and Git Checkpoint

- [x] JUnit 5 and introductory Mockito practical tests verified.
- [x] SOLID conceptual discussion completed.
- [x] Deeper Mockito exercises completed during Day 11: spies, void methods, complex captors and multiple dependencies.
- [x] Day 10 Git commit and push completed (`f9f4d4b`).
- [ ] Revisit Spring-managed bean wiring and application/integration tests when the Spring Boot and Testcontainers milestones arrive.

**Git commit:** `f9f4d4b`
**Revision status:** Completed, committed and pushed; targeted revision remains available.
**Next milestone:** Day 11 — Advanced Mockito, then Day 12 — Testcontainers.

## Day 11 — Advanced Mockito

**Project:** `week-02-build-testing/day-10-junit5/`
**Package:** `com.tranquilonjoe.day10`
**Java:** JDK 21
**Gradle:** 9.6.0
**Status:** Technical learning, practical implementation, interview revision and full regression completed; Git finalization pending.
**Verification:** 1 December 2026, 18:09:12 IST.

### Architecture and Source Files

All paths are relative to the existing Day 10 project.

**Production files (`src/main/java/com/tranquilonjoe/day10/`):**

- `NotificationService.java` — void notification dependency.
- `NotificationRequest.java` — notification request record.
- `OrderNotificationService.java` — constructs and delegates notification requests.
- `Order.java` — order record containing ID, email and BigDecimal amount.
- `OrderRepository.java` — persistence abstraction.
- `OrderProcessingResult.java` — explicit business outcomes.
- `TransientNotificationException.java` — retryable notification failure.
- `OrderProcessingService.java` — payment, persistence and bounded notification retry orchestration.
- Existing `PaymentGateway.java` reused from Day 10.

**Test files (`src/test/java/com/tranquilonjoe/day10/`):**

- `MockitoSpyTest.java`
- `NotificationServiceMockitoTest.java`
- `OrderNotificationServiceTest.java`
- `ArgumentCaptorReferenceTest.java`
- `OrderProcessingServiceTest.java`
- `MockitoStrictStubbingTest.java`

### Concepts and Practical Exercises Completed

- [x] Mockito fundamentals and default return values.
- [x] Mock versus Spy; real methods and partial mocking.
- [x] `when().thenReturn()` versus `doReturn().when()`.
- [x] Void methods: `doNothing()`, `doThrow()` and `doAnswer()`.
- [x] Null handling: `anyString()`, `nullable()` and argument matchers.
- [x] Consecutive stubbing and temporary failure simulation.
- [x] Complex-object ArgumentCaptor and `@Captor`.
- [x] `getValue()` versus `getAllValues()`.
- [x] Mutable object references versus invocation-time snapshots.
- [x] Java pass-by-value and reference reassignment.
- [x] Multiple mocked dependencies and constructor injection.
- [x] Bounded notification retries with transient exception handling.
- [x] Payment rejection, payment exception and persistence failure.
- [x] Notification retry exhaustion and non-transient failures.
- [x] `InOrder` verification and skipped interactions.
- [x] Global versus ordered `verifyNoMoreInteractions()`.
- [x] STRICT_STUBS, WARN and LENIENT strictness concepts.
- [x] Intentional `UnnecessaryStubbingException` demonstration.
- [x] Intentional `PotentialStubbingProblem` demonstration.
- [x] Narrowly scoped lenient stubbing.
- [x] Exact argument stubbing versus broad matchers.
- [x] Automatic verification versus explicit invocation counting.
- [x] Production scenarios and senior developer interview revision.
- [x] Full regression testing: 59 passed, zero failures or skipped.

### Verified Regression Results

| Test class | Tests | Failures | Skipped |
|---|---:|---:|---:|
| OrderServiceTest | 20 | 0 | 0 |
| OrderServiceMockitoTest | 5 | 0 | 0 |
| MockitoSpyTest | 5 | 0 | 0 |
| NotificationServiceMockitoTest | 7 | 0 | 0 |
| OrderNotificationServiceTest | 1 | 0 | 0 |
| ArgumentCaptorReferenceTest | 3 | 0 | 0 |
| OrderProcessingServiceTest | 11 | 0 | 0 |
| MockitoStrictStubbingTest | 7 | 0 | 0 |
| **Total** | **59** | **0** | **0** |

- Day 10: 25 tests.
- Day 11: 34 new tests.
- Combined success rate: 100%.
- Gradle report duration: 3.454 seconds.
- Passing tests do not imply 100% code coverage.

### Revision Commands

Run from `week-02-build-testing/day-10-junit5/`:

```bash
./gradlew clean test
./gradlew test --tests "*MockitoSpyTest"
./gradlew test --tests "*NotificationServiceMockitoTest"
./gradlew test --tests "*OrderNotificationServiceTest"
./gradlew test --tests "*ArgumentCaptorReferenceTest"
./gradlew test --tests "*OrderProcessingServiceTest"
./gradlew test --tests "*MockitoStrictStubbingTest"
explorer.exe "$(cygpath -w "$PWD/build/reports/tests/test/index.html")"
```

### Important Interview and Revision Points

#### Mocks, Spies and Stubbing

- Mocks use configured or default answers; spies execute real methods by default.
- `when(spy.method())` may execute the real method during stubbing.
- `doReturn().when(spy)` avoids that real method execution.
- Unstubbed boolean methods return false with standard Mockito defaults.
- Unstubbed void methods do nothing but record interactions.
- Verification proves invocation, not successful completion.
- `anyString()` does not match null; `nullable(String.class)` does.
- When using argument matchers, all arguments must be supplied through matchers.
- Consecutive stubbing repeats the last configured answer after earlier answers are consumed.

#### ArgumentCaptor and Java References

- Java always passes arguments by value, including object reference values.
- Mockito records object references rather than deep-copying invocation arguments.
- ArgumentCaptor captures references from recorded invocations.
- Mutating an object can change what previously captured references expose.
- Reassigning a local reference does not change previously recorded references.
- `doAnswer()` can extract immutable values or create snapshots at invocation time.
- `getValue()` returns the last captured argument.
- `getAllValues()` returns all captured arguments.
- Records provide shallow immutability, not automatic deep immutability.

#### Multiple Dependencies and Retry Logic

- Verify that payment and persistence are not repeated during notification retries.
- Three maximum attempts means one initial attempt and two retries.
- Retry only failures classified as transient.
- Non-transient notification exceptions propagate in the current implementation.
- Payment rejection prevents persistence and notification.
- Persistence failure prevents notification but does not undo external payment.
- A timeout does not prove that an external operation failed.

#### InOrder and Interaction Verification

- Ordinary `verify()` does not enforce chronological invocation order.
- `InOrder` verifies selected interactions in chronological order.
- Ordered verification may skip earlier interactions.
- Ordered `verifyNoMoreInteractions()` checks for remaining interactions after the last verified position.
- Global `verifyNoMoreInteractions()` checks remaining unverified interactions across the supplied mocks.

#### Strict Stubbing

- STRICT_STUBS detects unused stubs and certain argument mismatches.
- UnnecessaryStubbingException is typically reported during test cleanup.
- PotentialStubbingProblem can be thrown during a mismatched invocation.
- Not every unmatched invocation necessarily triggers PotentialStubbingProblem.
- Leniency suppresses strict validation but does not change argument matching.
- Prefer narrowly scoped leniency over disabling strictness for entire classes.
- Matching strict stub invocations are automatically marked as verified.
- `verifyNoMoreInteractions()` does not enforce invocation counts.
- Explicit `verify(mock, times(n))` checks matching invocation counts.
- Exact argument verification and total invocation verification serve different purposes.
- Broad stubbing combined with broad verification can hide incorrect business values.

### Priority Revision Checklist

- [ ] HIGH — Java pass-by-value, object mutation and reference reassignment.
- [ ] HIGH — ArgumentCaptor reference retention versus deep copies.
- [ ] HIGH — Invocation-time snapshots using doAnswer().
- [ ] HIGH — Stubbing versus assertion versus verification.
- [ ] HIGH — Automatic verification versus explicit invocation counts.
- [ ] HIGH — Exact argument verification versus broad matchers.
- [ ] HIGH — InOrder cursor behaviour and skipped interactions.
- [ ] HIGH — Mockito default return values.
- [ ] NORMAL — Mock versus Spy and when() versus doReturn().
- [ ] NORMAL — Null handling and argument matchers.
- [ ] NORMAL — Consecutive stubbing and bounded retries.
- [ ] NORMAL — Strict and lenient stubbing.

### Production Scenarios Reviewed

- [x] Payment timeout, idempotency keys and reconciliation.
- [x] Duplicate payment prevention and invocation-count testing.
- [x] Unit tests versus integration and contract testing.
- [x] Database persistence failure after successful external payment.
- [x] Local transactions versus distributed business transactions.
- [x] Saga and compensating operations.
- [x] Notification failure and application restart recovery.
- [x] Transactional Outbox Pattern and idempotent consumers.
- [x] Four production scenario interview questions answered correctly.

### Known Implementation Limitations

These are deliberate learning-scope limitations, not Day 11 blockers.

- PaymentGateway retains the Day 10 double-based interface; BigDecimal conversion can lose precision.
- No payment idempotency, payment status tracking or reconciliation.
- No compensation or Saga implementation for persistence failures.
- Notification retries are synchronous and in memory.
- No retry backoff, jitter or persistent retry state.
- No crash recovery or Transactional Outbox.
- No real database, message broker or payment provider integration.
- Mockito tests do not establish actual database transaction atomicity or provider-side deduplication.

### Deferred Hands-on Work

Revisit during Spring Boot and Microservices milestones:

- [ ] BigDecimal-based payment contracts.
- [ ] Payment idempotency keys and duplicate-request handling.
- [ ] Payment status tracking and reconciliation.
- [ ] Saga and compensating operations.
- [ ] Retry policies with backoff, jitter and timeouts.
- [ ] Transactional Outbox with atomic database persistence.
- [ ] Event publishing and idempotent consumers.
- [ ] Integration tests for transaction rollback and external dependency contracts.

### Day 11 Finalization

- [x] Required technical concepts completed.
- [x] All 34 new practical tests passed.
- [x] Production scenarios and interview revision completed.
- [x] Full regression: 59 tests passed.
- [x] Revision index updated (replacement prepared; local installation pending).
- [ ] Git commit and push.
- [ ] Record actual Day 11 commit hash.

**Git commit:** Pending.
**Revision status:** Implementation, interview revision and regression verified; priority revision topics recorded.
**Next milestone:** Day 12 — Testcontainers and database integration testing.

## Roadmap Alignment and Coverage Tracking

**Master syllabus:** Original six-week Senior Java Developer Comeback Roadmap.

**Learning approach:** Fundamentals → internals → practical implementation → production scenarios → tradeoffs → interview preparation → revision.

**Coverage policy:**
- Original roadmap topics are mandatory minimum coverage.
- Additional deep dives are encouraged where relevant.
- A concept being explained does not automatically mean its practical exercise is complete.
- Missing topics must be tracked explicitly rather than silently skipped.
- Day numbers reflect the original schedule where possible; completed work is never discarded or unnecessarily repeated.

### Week 1 — Outstanding Work

- [x] Queue, PriorityQueue and Deque hands-on
- [x] Queue/concurrency-focused integrated mini-project coding and manual verification
- [x] Broader integrated-project gaps explicitly deferred (Streams aggregation and ExecutorService/CompletableFuture integration)
- [ ] Systematic Java 17/20 feature coverage inventory
- [x] Week 1 conceptual review
- [x] Final Day 7 commit and push (`ab48c73`)

### Week 2 — Planned Work

- [x] Original Day 8 — Maven and dependency management (completed as actual Day 6; commit `851bebb`)
- [x] Day 9 — Gradle, Kotlin DSL and Maven-to-Gradle conversion (build verified; commit/push pending)
- [x] Day 10 — JUnit 5 and parameterized testing (25 invocations passing; committed and pushed: `f9f4d4b`)
- [x] Day 11 — Advanced Mockito (34 new tests; 59 combined regression tests passing; Git finalization pending)
- [ ] Day 12 — Testcontainers and database integration testing
- [ ] Day 13 — GitHub Actions and Jenkins CI/CD fundamentals
- [ ] Day 14 — Integrated build, testing and CI mini-project

### Future Practical Exercises

- [ ] Spring Boot 3 virtual threads versus platform threads
- [ ] Load testing: throughput, latency and error rates
- [ ] HikariCP connection-pool saturation
- [ ] Downstream API timeouts and concurrency limits
- [ ] Revisit outstanding production scenarios identified during revision
- [ ] Day 11 deferred production exercises: payment idempotency, reconciliation, Saga, retry policies, Transactional Outbox and idempotent consumers.

### Progress Verification Rules

A milestone is marked **Completed** only when its required concepts and hands-on work have been verified.

A milestone is marked **Partially completed** when practical exercises or required topics remain.

Git commits, project paths, revision notes and outstanding tasks must be recorded accurately.

## Revision Commands

- **Quick revision:** Summarize the topic with key concepts and common mistakes.
- **Deep revision:** Teach from fundamentals with practical examples and tradeoffs.
- **Interview mode:** Ask one question at a time, without hints.
- **Coding mode:** Give a hands-on exercise and review my solution.
- **Production mode:** Explain real-world usage, limitations and alternatives.
- **Coverage audit:** Compare completed topics and hands-on work against the original roadmap and identify gaps.

## Milestone Completion Checklist

Use this checklist for each new milestone; it is a reusable template, not the status of every completed day.

- [ ] Concepts explained and understood
- [ ] Practical code completed
- [ ] Interview questions reviewed
- [ ] Maven build or relevant tests verified
- [ ] Git commit and push completed
- [ ] Revision Index updated
- [ ] Outstanding topics recorded
