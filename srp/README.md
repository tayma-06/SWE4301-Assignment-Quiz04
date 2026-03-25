# SRP Report

## Principle
Single Responsibility Principle says a class should have one clear reason to change.

## Problems in the original version
- `AccountService` was handling account operations, statement formatting, balance calculation, and console output all at once.
- A change in output format, printing destination, or transaction processing would all force edits in the same class.

## Refactor summary
- Kept `AccountService` focused on account use cases: deposit, withdraw, and requesting statement printing.
- Introduced `StatementPrinter` to handle how statements are printed.
- Introduced `StatementFormatter` to handle how transactions are converted into statement lines.
- Added `ConsoleStatementPrinter` for output responsibility.
- Added `TransactionStatementFormatter` for formatting responsibility.

## Result
Responsibilities are now separated:
- `AccountService` = account workflow
- `TransactionStatementFormatter` = statement formatting
- `ConsoleStatementPrinter` = output delivery
- `Clock` = current date provider
- `TransactionRepository` = transaction storage contract

## Why this follows SRP better
Each class now changes for one main reason only. For example:
- changing statement format affects only the formatter
- changing where the statement is printed affects only the printer
- changing account behavior affects only `AccountService`