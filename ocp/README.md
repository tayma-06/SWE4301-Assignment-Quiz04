# OCP Report

## Principle
Open/Closed Principle says software should be open for extension but closed for modification.

## Problems in the original version
- `Employee` used a `switch` on `EmployeeType`.
- Every new employee type required editing the existing `Employee` class.
- This creates a growing list of conditions and increases the risk of breaking existing behavior.

## Refactor summary
- Removed the `switch`-based pay calculation.
- Replaced `EmployeeType` enum logic with a `CompensationModel` abstraction.
- Added `EngineerCompensationModel` and `ManagerCompensationModel` as separate extensions.
- Kept `Employee` focused on delegating pay calculation to the injected model.

## Result
To support a new employee type, a new `CompensationModel` can be added without modifying `Employee`.

## Why this follows OCP better
The main class no longer changes every time a new pay rule is introduced. New behavior is added through new implementations instead of editing old working code.