# LSP Report

## Principle
Liskov Substitution Principle says subclasses should be usable anywhere their base type is expected without breaking behavior.

## Problems in the original version
- `Vehicle` forced every subtype to support both `fillUpWithFuel()` and `chargeBattery()`.
- `PetrolCar` and `ElectricCar` had to throw `UnsupportedOperationException` for behaviors they do not support.
- `FillingStation` had to use `instanceof` checks to avoid runtime failure.

## Refactor summary
- Removed refueling and charging operations from the base `Vehicle` type.
- Kept only shared vehicle behavior in `Vehicle`.
- Introduced `Refuelable` and `Rechargeable` capability interfaces.
- Made `PetrolCar` implement `Refuelable` and `ElectricCar` implement `Rechargeable`.
- Updated `FillingStation` to work with the specific capability it needs.

## Result
Objects are now used through contracts they actually support.

## Why this follows LSP better
No subtype is forced to pretend it supports an operation that it cannot perform. Substitution is safe because each class only promises valid behavior.