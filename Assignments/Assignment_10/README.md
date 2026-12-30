# Assignment 10 — SOLID Principles and Design Patterns

A beginner-friendly Java 17 / Spring Boot 3.5 project demonstrating SRP, OCP, DIP, constructor injection, and five practical patterns: Strategy, Factory, Adapter, Repository, and Builder. The project uses Maven, JUnit 5, and Mockito. Persistence is deliberately in-memory so the assignment runs without a database.

## 1. Assignment objectives

- Identify a class with multiple reasons to change and refactor it (SRP).
- Replace conditional payment logic with interchangeable strategies (Strategy + OCP).
- Inject abstractions through constructors (DIP and testability).
- Separate object creation, integration, persistence, and complex object construction using patterns.
- Recognize when a pattern adds value and when it is unnecessary.

## 2. SOLID principles covered

SOLID is a group of five object-oriented design guidelines:

1. **Single Responsibility Principle (SRP):** a class should have one focused responsibility and one main reason to change. `UserValidator` validates; `InMemoryUserRepository` stores users; `EmailSender` sends messages; `UserRegistrationService` coordinates registration.
2. **Open/Closed Principle (OCP):** software should be open for extension but closed for repeated modification. Add a new `PaymentStrategy` implementation rather than editing `PaymentService` to add a payment method.
3. **Liskov Substitution Principle (LSP):** an implementation should be usable wherever its interface/base type is expected without breaking the expected behavior. Both UPI and Card strategies implement the same contract.
4. **Interface Segregation Principle (ISP):** prefer small, focused interfaces over large interfaces that force clients to implement methods they do not need. `EmailSender`, `UserRepository`, and `PaymentStrategy` each have a narrow purpose.
5. **Dependency Inversion Principle (DIP):** high-level business logic should depend on abstractions, not low-level implementation details. Registration depends on `UserRepository`, `UserValidation`, and `EmailSender` interfaces.

## 3. Task 1 — SRP: bad design and refactoring

`service/UserService.java` is intentionally a bad example. Its `register` method validates input, writes to an in-memory map, and prints a welcome-email message. It has at least three reasons to change: validation rules change, storage changes, or email-provider behavior changes. That makes the class harder to test and maintain.

The refactored flow is:

```text
UserRegistrationService
  ├── UserValidation -> UserValidator
  ├── UserRepository -> InMemoryUserRepository
  └── EmailSender -> ExternalEmailServiceAdapter
```

`UserRegistrationService.register(user)` validates, checks for a duplicate email, saves the user, then sends a welcome email. A validation exception stops the process before persistence or email. The tests verify both the success path and failure path.

## 4. Task 2 — Strategy pattern and OCP

`PaymentStrategy` defines `method()` and `pay(amount)`. `UpiPaymentStrategy` and `CardPaymentStrategy` implement it. `PaymentService` receives a list of strategies through its constructor and selects one by its method key at runtime:

```java
paymentService.pay("UPI", new BigDecimal("250.00"));
paymentService.pay("CARD", new BigDecimal("500.00"));
```

The service does not instantiate or directly depend on either concrete strategy. To add another payment method, create another implementation and register it as a Spring component. The service's business logic remains unchanged, which demonstrates OCP.

## 5. Task 3 — Constructor injection and DIP

Spring discovers `@Component`, `@Repository`, and `@Service` classes and supplies their constructor dependencies. For example:

```java
@Service
public class NotificationService {
    private final EmailSender emailSender;
    public NotificationService(EmailSender emailSender) {
        this.emailSender = emailSender;
    }
}
```

`NotificationService` knows the `EmailSender` contract, not the external provider class. Spring supplies `ExternalEmailServiceAdapter`, which implements that contract. Constructor injection makes required dependencies explicit, supports immutable fields, and allows tests to pass Mockito mocks. There is no field injection in this project.

## 6. Four additional patterns

### A. Factory Pattern — report creation

`ReportFactory.create("PDF")` returns a `PdfReport`; `create("CSV")` returns a `CsvReport`. Callers request a report by type without knowing its construction details. Unsupported types produce a clear exception.

```java
Report report = ReportFactory.create("PDF");
System.out.println(report.generate("Monthly sales"));
```

### B. Adapter Pattern — external email provider

The application's `EmailSender` interface uses `send(recipient, subject, message)`. The simulated external provider exposes a different method, `deliverMessage(destination, title, body)`. `ExternalEmailServiceAdapter` translates between the two APIs. Business services remain independent of the provider-specific API.

### C. Repository Pattern — persistence boundary

`UserRepository` defines `save`, `findByEmail`, and `findAll`. `InMemoryUserRepository` implements those operations with a concurrent map. Business logic talks to the interface and does not know how users are stored. A database-backed implementation could replace the in-memory class without rewriting registration logic.

### D. Builder Pattern — user profile construction

Name and email are required; phone and city are optional. The builder uses method chaining and validates required values:

```java
UserProfile profile = UserProfile.builder("Asha", "asha@example.com")
    .phone("9876543210")
    .city("Chennai")
    .build();
```

### E. Strategy Pattern — payment behavior

Strategy encapsulates interchangeable algorithms behind one interface. `PaymentService` chooses UPI or Card dynamically. This avoids a growing `if/else` block and makes new payment methods easier to add.

## 7. Avoiding unnecessary design patterns

Patterns are tools, not targets. Use one when it solves a real problem such as frequently changing algorithms, provider integration, complicated construction, or a persistence boundary.

- **Unnecessary abstractions** add files and indirection without making change easier.
- **Too many interfaces** make a small feature harder to navigate when there is only one stable implementation and no meaningful boundary.
- **Overengineering** increases maintenance cost: developers must understand more types, wiring, and tests for the same behavior.
- **Introduce a pattern** when a concrete pressure appears: repeated conditionals, multiple interchangeable implementations, external API mismatch, complex constructors, or business logic coupled to storage.

Overcomplicated example for a one-off greeting:

```java
interface GreetingStrategy { String greeting(String name); }
class FormalGreetingStrategy implements GreetingStrategy {
    public String greeting(String name) { return "Hello, " + name; }
}
class GreetingFactory {
    GreetingStrategy create() { return new FormalGreetingStrategy(); }
}
class GreetingCoordinator {
    private final GreetingStrategy strategy;
    GreetingCoordinator(GreetingStrategy strategy) { this.strategy = strategy; }
    String greet(String name) { return strategy.greeting(name); }
}
```

Straightforward version when there is only one fixed greeting and no expected variation:

```java
String greet(String name) {
    return "Hello, " + name;
}
```

The simple version is easier to read. If greeting rules later become selectable or vary by channel, a strategy may then be justified.

## 8. Project structure

```text
assignment-10-solid-design-patterns/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/example/assignment10/
    │   ├── Assignment10Application.java
    │   ├── builder/UserProfile.java
    │   ├── demo/AssignmentDemoRunner.java
    │   ├── factory/{Report, PdfReport, CsvReport, ReportFactory}.java
    │   ├── model/User.java
    │   ├── notification/{EmailSender, ExternalEmailService, ExternalEmailServiceAdapter, NotificationService}.java
    │   ├── payment/{PaymentStrategy, UpiPaymentStrategy, CardPaymentStrategy, PaymentService}.java
    │   ├── repository/{UserRepository, InMemoryUserRepository}.java
    │   ├── service/{UserRegistrationService, BadUserService}.java
    │   └── validation/{UserValidation, UserValidator}.java
    └── test/java/com/example/assignment10/
        ├── PaymentServiceTest.java
        ├── UserRegistrationServiceTest.java
        └── DesignPatternsTest.java
```

## 9. Dependencies

- Java 17
- Spring Boot 3.5.3 (`spring-boot-starter`)
- `spring-boot-starter-test` (JUnit Jupiter 5, Mockito, AssertJ and Spring test support)
- Maven 3.6.3 or later

No external database is required.

## 10. Setup and PowerShell commands

Install a JDK 17+ and Maven, then open PowerShell in the project root (the folder containing `pom.xml`). Confirm tools:

```powershell
java -version
mvn -version
```

Run all tests:

```powershell
mvn clean test
```

Run the application:

```powershell
mvn spring-boot:run
```

Package an executable JAR:

```powershell
mvn clean package
java -jar .	argetssignment-10-solid-design-patterns-1.0.0.jar
```

If PowerShell is in the parent folder, first enter the project directory:

```powershell
Set-Location .ssignment-10-solid-design-patterns
```

## 11. Expected console output

The external email provider line and Spring startup timestamps may vary. The demo portion is similar to:

```text
=== Assignment 10: SOLID and Design Patterns demo ===
[External provider] Delivered 'Welcome!' to asha@example.com: Hello Asha, welcome to our application.
Validation failed as expected: Name is required
Paid ₹250.00 using UPI
Paid ₹500.00 using Card
PDF report: Monthly sales
Built profile for Asha from Chennai
=== Demo complete ===
```

## 12. Testing coverage

- `UserRegistrationServiceTest`: successful registration, validation failure, duplicate email, and Mockito `verify()` checks for validation, repository save, and email sending.
- `PaymentServiceTest`: both concrete strategies, dynamic selection, Mockito interaction verification, and unsupported payment method.
- `DesignPatternsTest`: Factory and Builder behavior.

Run `mvn clean test`; Maven should report **BUILD SUCCESS** and all tests passing.

## 13. Completion checklist

- [x] Bad SRP example and refactored classes
- [x] Validation success/failure behavior
- [x] Strategy pattern with UPI and Card
- [x] Runtime payment strategy selection and unsupported-method handling
- [x] Constructor injection and interface-based dependencies
- [x] Factory, Adapter, Repository, and Builder examples
- [x] JUnit 5 and Mockito tests with interaction verification
- [x] Beginner-friendly README and PowerShell commands

## 14. Interview questions and answers

**Q1. What is SRP?** A class should have one focused responsibility and one main reason to change.

**Q2. Why was the original `UserService` a problem?** It combined validation, storage, and email delivery, so unrelated changes affected the same class and tests had to cover several concerns.

**Q3. What is OCP?** Code should allow behavior to be extended without repeatedly modifying stable existing code. A new payment strategy can be added without changing `PaymentService`.

**Q4. What is DIP?** High-level modules should depend on abstractions. Registration depends on `UserRepository` and `EmailSender`, not their concrete implementations.

**Q5. Why prefer constructor injection?** Required dependencies are visible, can be final, and can be replaced with mocks in unit tests.

**Q6. What problem does Strategy solve?** It encapsulates alternative algorithms and lets a caller choose one at runtime.

**Q7. What is the Factory pattern?** It centralizes object creation so callers request a product without constructing its concrete class themselves.

**Q8. What is the Adapter pattern?** It converts one interface into another interface expected by the client.

**Q9. What is the Repository pattern?** It provides a collection-like abstraction over persistence and separates data access from business logic.

**Q10. What is the Builder pattern?** It constructs an object step by step, especially when it has required and optional fields.

**Q11. What is the difference between Factory and Builder?** Factory chooses/creates an implementation; Builder assembles one complex object through a sequence of configuration steps.

**Q12. Should every class have an interface?** No. Use interfaces when they define a useful boundary, allow meaningful substitution, or isolate a dependency. Avoid interfaces that add no practical flexibility.
