# Payment Module: OOP and SOLID Principles

This module demonstrates object-oriented design and SOLID principles in a payment-processing example.

## Class Responsibilities and Principles

| Class | OOP concept or SOLID principle | How it is applied |
|---|---|---|
| `PaymentTransaction` | Encapsulation | Keeps transaction data private and exposes controlled getters/setters. It also initializes every transaction as `PENDING`. |
| `PaymentStatus` | Abstraction | Represents the limited set of valid transaction states instead of using untyped strings. |
| `PaymentProcessor` | Abstraction and polymorphism | Defines the common `process` contract while concrete processors provide different implementations. It is also a Dependency Inversion boundary. |
| `CreditCardProcessor` | Polymorphism and Liskov Substitution Principle | Implements `PaymentProcessor.process(...)` and can replace another payment processor through the interface. |
| `UpiProcessor` | Polymorphism and Liskov Substitution Principle | Provides UPI-specific behavior while honoring the `PaymentProcessor` contract. |
| `WalletProcessor` | Polymorphism and Liskov Substitution Principle | Provides wallet-specific behavior while remaining substitutable through `PaymentProcessor`. |
| `PaymentValidator` | Single Responsibility Principle | Is responsible only for validating payment amount and payment method. |
| `PaymentLogger` | Single Responsibility Principle | Is responsible only for displaying transaction information. |
| `PaymentService` | Dependency Inversion and separation of concerns | Depends on `PaymentProcessor`, `PaymentValidator`, and `PaymentLogger` abstractions/dependencies instead of constructing or performing their responsibilities internally. |
| `Main` | Composition and Dependency Inversion | Creates concrete implementations and injects them into `PaymentService`, keeping object assembly outside the service. |

## OOP Summary

- **Encapsulation:** `PaymentTransaction` protects its fields and controls state changes.
- **Abstraction:** `PaymentProcessor` exposes a processing contract without implementation details.
- **Inheritance/implementation:** Concrete payment processors implement the shared `PaymentProcessor` interface.
- **Polymorphism:** `PaymentService` calls `process(...)` through the interface, while the injected object determines the actual behavior.

## SOLID Summary

- **S — Single Responsibility:** Validation, logging, payment orchestration, and payment processing have separate classes.
- **O — Open/Closed:** New payment types can be added by implementing `PaymentProcessor`; existing `PaymentService` code does not need to change.
- **L — Liskov Substitution:** Credit card, UPI, and wallet processors can be used anywhere a `PaymentProcessor` is required.
- **I — Interface Segregation:** `PaymentProcessor` contains only the processing operation needed by this example.
- **D — Dependency Inversion:** `PaymentService` depends on `PaymentProcessor` abstractions and receives all dependencies through constructor injection.
