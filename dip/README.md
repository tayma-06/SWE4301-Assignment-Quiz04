# DIP Report

## Principle
Dependency Inversion Principle says high-level modules should depend on abstractions, not concrete implementations.

## Problems in the original version
- `BirthdayGreeter` directly created `EmailSender` using `new`.
- `BirthdayGreeter` depended on a concrete `Clock` class.
- The high-level business rule was tied to low-level infrastructure details.

## Refactor summary
- Introduced `MonthDayProvider` abstraction for current date access.
- Made `Clock` implement `MonthDayProvider`.
- Turned `EmailSender` into an abstraction.
- Added `ConsoleEmailSender` as one concrete implementation.
- Updated `BirthdayGreeter` to receive all dependencies through constructor injection.

## Result
`BirthdayGreeter` now depends only on abstractions:
- `EmployeeRepository`
- `MonthDayProvider`
- `EmailSender`

## Why this follows DIP better
The business logic is no longer tied to concrete infrastructure. This makes the class easier to test, easier to replace dependencies for, and easier to extend in the future.