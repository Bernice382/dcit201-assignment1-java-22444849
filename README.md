
# DCIT 201 Assignment 1 – Object-Oriented Programming in Java

**Name:** Bernice Ganyo  
**Student ID:** 22444849 
**Course:** DCIT 201 – Programming I  
**Assignment:** Object-Oriented Programming Principles in Java

## Project Description

This project demonstrates the four main principles of Object-Oriented Programming (OOP) using Java.

The four principles are:
1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

## Project Structure

```text
dcit201-assignment1-java/
│
├── q1-encapsulation/
├── q2-inheritance/
├── q3-polymorphism/
├── q4-abstraction/
└── README.md
```

## How to Compile and Run

Open Command Prompt and enter the folder for the question you want to run.

Compile the Java files using:

```bash
javac *.java
```

Then run the test program using the appropriate command.

### Question 1 – Encapsulation

```bash
java WalletTest
```

This question demonstrates data protection using private fields, constructors, getters and controlled methods.

### Question 2 – Inheritance

```bash
java VehicleTest
```

This question demonstrates inheritance using a parent Vehicle class and different vehicle subclasses.

### Question 3 – Polymorphism

```bash
java PayrollTest
```

This question demonstrates method overriding, method overloading and runtime polymorphism.

### Question 4 – Abstraction

```bash
java NotificationTest
```

This question demonstrates abstract classes, interfaces and different notification channels.

## Question 1 – Encapsulation

Encapsulation protects data by making fields private and allowing controlled access through methods. A public setter for balance could allow users to change their wallet balance without depositing money or following transaction rules. This could cause incorrect balances and security problems.

The PIN is not exposed because revealing it could allow unauthorised transactions.

## Question 2 – Inheritance

The Vehicle class is the parent class. Trotro, Taxi and IntercityBus inherit from Vehicle. VipBus inherits from IntercityBus.

Inheritance allows subclasses to reuse common properties and methods from their parent classes.

The final getRegistrationNumber() method cannot be overridden because Java does not allow a final method to be overridden. Attempting to override it causes a compilation error.

**Compiler error:** **Compiler error:**

`getRegistrationNumber() in Bus cannot override getRegistrationNumber() in Vehicle; overridden method is final.`

**Explanation:**

The error occurs because the `getRegistrationNumber()` method in the parent class `Vehicle` is declared as `final`. In Java, a final method cannot be overridden by a subclass. Therefore, the `Bus` class cannot provide its own implementation of that method. This protects the original method from being changed by subclasses.

## Question 3 – Polymorphism

Compile-time polymorphism occurs when methods have the same name but different parameter lists. This is demonstrated through the overloaded calculateBonus() methods.

Runtime polymorphism occurs when a subclass overrides a method of its parent class. An Employee reference can refer to HourlyEmployee, CommissionEmployee or Intern objects. Java selects the appropriate overridden method at runtime.

## Question 4 – Abstraction

The Notification class is abstract because it provides common fields and methods for all notification types while requiring subclasses to implement their own channel, recipient validation and cost methods.

Schedulable is an interface because it defines a scheduling behaviour that different notification classes can implement. SMS and Email notifications implement it, while PushNotification does not.

## AI Assistance

AI was used to assist with understanding the assignment requirements, generating and explaining Java code, identifying and fixing compilation errors, and preparing documentation. The code was reviewed and tested before submission.
