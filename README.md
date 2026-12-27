# VaultBank – Digital Banking System

**A backend-focused digital banking application built using Core Java.**

VaultBank is a learning-driven banking backend project designed to simulate essential banking operations while following object-oriented programming principles, layered architecture, and modular code organization.

This project currently uses **Core Java and in-memory data storage**. It is the foundation for a planned evolution into a database-backed application using JDBC and PostgreSQL, followed by a Spring Boot REST API.

---

## Current Version: v1.0 – Pure Java

**Status:** Core Java implementation

### Features

- Customer registration and validation
- Bank account creation and management
- Multiple accounts per customer
- Account balance enquiry
- Money deposits
- Money withdrawals
- Fund transfers between accounts
- Transaction processing
- Transaction status management
- Transaction history storage
- Unique transaction ID and reference number generation
- Account status validation
- Input and business-rule validation

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core application development |
| OOP | Object-oriented design |
| Java Collections Framework | In-memory data storage |
| BigDecimal | Financial amount calculations |
| Java Enums | Account types, statuses and transaction types |
| AtomicLong | Transaction ID generation |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

## Project Structure

```text
VaultBank/
│
└── src/
    ├── Main.java
    │
    └── com/valutbank/
        ├── customer/
        │   ├── Customer.java
        │   ├── CustomerRepository.java
        │   ├── CustomerService.java
        │   ├── Gender.java
        │   └── KycStatus.java
        │
        ├── account/
        │   ├── BankAccount.java
        │   ├── AccountRepository.java
        │   ├── AccountService.java
        │   ├── AccountType.java
        │   └── AccountStatus.java
        │
        ├── bankservice/
        │   └── BankingService.java
        │
        └── transaction/
            ├── enums/
            │   ├── TransactionChannel.java
            │   ├── TransactionStatus.java
            │   └── TransactionType.java
            │
            ├── model/
            │   └── Transaction.java
            │
            ├── processor/
            │   ├── TransactionProcessor.java
            │   ├── DepositProcessor.java
            │   ├── WithdrawalProcessor.java
            │   └── TransferProcessor.java
            │
            ├── repository/
            │   └── TransactionRepository.java
            │
            └── service/
                ├── TransactionService.java
                └── TransactionIdGenerator.java
```

## Architecture

VaultBank follows a layered, modular design:

- **Model Layer:** Represents customers, bank accounts and transactions.
- **Repository Layer:** Handles in-memory data storage and retrieval.
- **Service Layer:** Implements business logic and validations.
- **Processor Layer:** Uses a common transaction-processing interface to handle deposits, withdrawals and transfers.
- **Main Layer:** Provides the application entry point and console interaction.

### Key Design Concepts

- Encapsulation and abstraction
- Inheritance and polymorphism
- Interfaces
- Constructor-based dependency injection
- Strategy design pattern
- Repository pattern
- EnumMap and HashMap
- BigDecimal for monetary calculations

## How to Run

### Prerequisites

- Java JDK 21 or compatible version
- IntelliJ IDEA or another Java IDE
- Git

### Run using IntelliJ IDEA

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure your JDK.
4. Locate `src/Main.java`.
5. Run the `main()` method.

### Clone the repository

```bash
git clone https://github.com/praveenmadiki/vaultbank.git
```

## Current Limitations

This version is an educational simulation, not a live banking application.

- Data is stored in memory and is lost when the application terminates.
- No persistent database integration yet.
- No authentication or role-based authorization yet.
- No REST API.
- No concurrent transaction guarantees.
- No real-money or external banking integration.

## Development Roadmap

| Version | Planned implementation | Status |
|---|---|---|
| v1.0 | Core Java banking system | Completed |
| v2.0 | JDBC and PostgreSQL | Planned |
| v3.0 | Spring Boot REST APIs and JPA | Planned |
| v4.0 | Spring Security and role-based access | Planned |
| v5.0 | Unit testing, Docker and deployment | Planned |

## Learning Objectives

The main objectives of VaultBank are to:

- Strengthen Core Java and OOP concepts.
- Understand layered backend architecture.
- Implement realistic banking business rules.
- Learn transaction processing and data integrity.
- Build a foundation for enterprise Java backend development.

## Future Vision

VaultBank aims to evolve from a standalone Java application into a structured backend banking platform using modern Java technologies.

Each major version will build upon the previous implementation while preserving the project's development history.

## Disclaimer

VaultBank is developed strictly for educational and portfolio purposes. It is not affiliated with any real banking institution and must not be used to manage actual financial transactions.

---

**Built with Java | Version 1.0 – Pure Java**

**Developer:** Praveen Chandra

**Repository:** https://github.com/praveenmadiki/vaultbank
