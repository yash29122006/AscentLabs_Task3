# CAMPUS CLUB MANAGER

## Description
A simple Java-based Club Member Management System demonstrating core Object-Oriented Programming (OOP) concepts. It manages different club positions, their roles, and responsibilities using abstraction, inheritance, encapsulation, and polymorphism.

## What I Did
- Created an abstract `Member` class with common attributes (`name`, `id`) and abstract methods (`role()`, `responsibility()`).
- Implemented six subclasses: `President`, `VicePresident`, `Treasurer`, `Volunteer`, `Secretary`, and `EventCoordinator`.
- Used constructors and the `super` keyword to initialize member details.
- Stored different member objects in a single `List<Member>`.
- Used method overriding and runtime polymorphism to display role-specific information.
- Implemented formatted console output using `printf()` for a clean tabular display.

## Difficulties Faced
- Understanding how an abstract class can act as a common blueprint for multiple subclasses.
- Implementing runtime polymorphism using parent-class references.
- Formatting console output properly using `printf()` and format specifiers.

## What I Learned
- Practical implementation of abstraction, encapsulation, inheritance, and polymorphism.
- How method overriding enables runtime polymorphism.
- How parent-class references can store different child-class objects.
- Using Java Collections (`List`) to manage multiple objects.
- Formatting console output for better readability.

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
