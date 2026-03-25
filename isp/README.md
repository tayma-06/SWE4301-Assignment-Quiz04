# ISP Report

## Principle
Interface Segregation Principle says clients should not be forced to depend on methods they do not use.

## Problems in the original version
- `Animal` included `fly()`, `run()`, and `bark()` for every animal.
- `Bird` had to provide an empty `bark()` implementation.
- `Dog` had to provide an empty `fly()` implementation.
- The design forced classes to depend on methods that made no sense for them.

## Refactor summary
- Split the large `Animal` interface into smaller capability-based interfaces.
- Added `Flyable`, `Runnable`, and `Barkable`.
- `Bird` now implements only `Flyable` and `Runnable`.
- `Dog` now implements only `Runnable` and `Barkable`.
- Kept `Animal` as a simple marker interface for shared identity.

## Result
Each class now depends only on the behavior it actually needs.

## Why this follows ISP better
There are no dummy or empty methods anymore. The design is cleaner and better communicates the real capabilities of each class.