## [PoorNotificationService.java](src/main/java/com/suhail/PoorNotificationService.java)


What's wrong with this implementation?

- One class handles multiple notification channels.
- Adding a new channel requires modifying this class.
- Testing individual notification channels becomes less isolated.
- The class has multiple reasons to change.

This violates the Single Responsibility Principle.

## Interface vs Abstract Class

Interface Contract

- Defines capabilities.
- Supports multiple implementation.
- Can contain abstract, default, static and private methods.
- Cannot have ordinary instance fields.

Abstract class Shared foundation

- Can provide common implementation.
- Can maintain instance state.
- Can have constructors.
- A class can extend only one class.

### When to Choose

| Scenario                              | Better choice                       |
|---------------------------------------|-------------------------------------|
| Multiple unrelated implementations    | Interface                           |
| Common behavior and state             | Abstract class                      |
| Multiple capabilities                 | Interfaces                          |
| Shared constructor and initialization | Abstract class                      |
| Dependency injection                  | Usually interface-based abstraction |
| Common template algorithm             | Abstract class can be appropriate   |



## SOLID Principles

### S – Single Responsibility Principle

One class should have one well-defined responsibility.

Example: Separate notification sending from notification logging.

### O – Open/Closed Principle

Software entities should be open for extension but closed for modification.

Example: Add a new notification implementation without changing the notification service.

### L – Liskov Substitution Principle

Subtypes should be usable wherever their base type is expected without breaking expected behavior.

Example: Every payment processor implementation must honor the payment-processing contract.

### I – Interface Segregation Principle

Avoid forcing classes to implement methods they don't need.

Example: Separate Printable, Scannable, and Faxable interfaces instead of one large machine interface.

### D – Dependency Inversion Principle

High-level modules should depend on abstractions rather than concrete implementations.

Example: NotificationService depends on NotificationSender rather than EmailNotification.