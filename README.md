# SOLID PRINCIPLES

## Overview
This repository was refactored so that each folder demonstrates a cleaner implementation of one SOLID principle.
Instead of only fixing syntax or making the code pass tests, the goal of the refactor was to improve design quality,
make responsibilities clearer, reduce unnecessary coupling, and make future changes easier.

The project is organized into five modules:
- `srp` — Single Responsibility Principle
- `ocp` — Open/Closed Principle
- `lsp` — Liskov Substitution Principle
- `isp` — Interface Segregation Principle
- `dip` — Dependency Inversion Principle

Each module now contains:
- refactored source code
- updated tests aligned with the new design
- a local `README.md` explaining what changed and why

---

## What was changed in this repository
The original code in each folder intentionally showed a design that violated one SOLID principle.
The refactor focused on correcting those violations while keeping the examples simple and easy to understand.

### 1. SRP — Single Responsibility Principle
The original design mixed business actions, data handling, statement formatting, and console printing inside the same workflow.

#### Refactor made
- kept `AccountService` focused on deposit, withdraw, and statement request behavior
- extracted statement formatting into `StatementFormatter`
- extracted output responsibility into `StatementPrinter`
- added `TransactionStatementFormatter` for statement line creation
- added `ConsoleStatementPrinter` for printing to the console
- introduced small supporting abstractions such as `Clock`, `Console`, and `TransactionRepository`

#### Result
Each class now has one clear reason to change.
Changes to formatting, output destination, or account logic can be done independently.

---

### 2. OCP — Open/Closed Principle
The original design used type-based conditional logic to decide employee payment behavior.
That meant every new employee type required modifying an existing class.

#### Refactor made
- removed the conditional type-based pay calculation
- introduced `CompensationModel` as an abstraction for salary rules
- added separate implementations such as:
 - `EngineerCompensationModel`
 - `ManagerCompensationModel`
- updated `Employee` to delegate pay calculation to the model it receives

#### Result
New pay behaviors can now be added by creating new implementations instead of editing existing logic.
This makes the code open for extension and closed for modification.

---

### 3. LSP — Liskov Substitution Principle
The original hierarchy forced subclasses to support behaviors that did not actually apply to them.
That caused unsupported operations and conditional checks.

#### Refactor made
- removed invalid shared behavior from the base `Vehicle` abstraction
- kept only common vehicle behavior inside `Vehicle`
- introduced capability-specific abstractions:
 - `Refuelable`
 - `Rechargeable`
- made `PetrolCar` implement `Refuelable`
- made `ElectricCar` implement `Rechargeable`
- updated `FillingStation` to depend on the correct capability instead of checking concrete types

#### Result
Each subtype now supports only valid behavior.
Objects can be substituted safely without breaking expectations.

---

### 4. ISP — Interface Segregation Principle
The original design forced classes to implement methods they did not need.
This produced empty or meaningless behavior.

#### Refactor made
- broke the large interface into smaller focused interfaces
- introduced:
 - `Flyable`
 - `Runnable`
 - `Barkable`
- kept `Animal` as a simple shared type
- made `Bird` implement only the interfaces relevant to birds
- made `Dog` implement only the interfaces relevant to dogs

#### Result
Classes now depend only on methods they actually use.
The design is smaller, clearer, and avoids fake implementations.

---

### 5. DIP — Dependency Inversion Principle
The original design tightly coupled the high-level business logic with low-level implementation details such as date retrieval and email delivery.

#### Refactor made
- introduced `MonthDayProvider` abstraction for current date access
- made `Clock` implement `MonthDayProvider`
- introduced `EmailSender` as an abstraction
- added `ConsoleEmailSender` as one concrete implementation
- kept employee access behind `EmployeeRepository`
- updated `BirthdayGreeter` to receive all dependencies through constructor injection

#### Result
The business logic now depends on abstractions rather than concrete classes.
This improves testability, flexibility, and maintainability.

---

## Design impact after refactoring
After the refactor, the repository is improved in the following ways:

- responsibilities are separated more clearly
- new behavior can be added with less risk to old code
- invalid inheritance contracts were removed
- interfaces are smaller and more meaningful
- high-level logic is less dependent on infrastructure details
- tests are easier to write because components are more isolated

---

## Repository structure
```text
SWE4301-Assignment-Quiz-04/
├── srp/
│   ├── src/main/java/...
│   ├── src/test/java/...
│   └── README.md
├── ocp/
│   ├── src/main/java/...
│   ├── src/test/java/...
│   └── README.md
├── lsp/
│   ├── src/main/java/...
│   ├── src/test/java/...
│   └── README.md
├── isp/
│   ├── src/main/java/...
│   ├── src/test/java/...
│   └── README.md
├── dip/
│   ├── src/main/java/...
│   ├── src/test/java/...
│   └── README.md
└── README.md