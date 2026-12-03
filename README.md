# OurChemo — Pharmacy Management System (Phase 1)

A Java Maven + Spring Boot console application implementing Phase 1 (Basic Pharmacy Sales) using a clean layered OOP architecture and in-memory `ArrayList` repositories.

## How to Run

### Prerequisites
- Java 21+ (tested on JDK 25)
- Maven 3.10+ (or IntelliJ IDEA with Maven)

### Run Tests
```bash
mvn test
```

### Run Console Application
```bash
mvn spring-boot:run
```
Or run `ng.ourChemo.Main` directly from your IDE.

### Default Sample Accounts
| Name | Username | Password |
|---|---|---|
| Olukayode Asemudara | `kayus` | `password123` |
| Adaobi Okafor | `adaobi` | `pharma123` |

## Phase 1 Features
- **Staff Login / Logout** (`FR-01`): Validates credentials and rejects invalid logins with `"Invalid username or password."`.
- **Search Medicine** (`FR-02`): Case-insensitive partial matching across both brand name and generic name.
- **View Medicine Details** (`FR-03`): Displays ID, brand name, generic name, strength, dosage form, manufacturer, batch number, manufacture date, expiry date, unit price, and quantity in stock.
- **Sell Medicine** (`FR-04`, `FR-05`, `FR-06`, `FR-07`): Multi-item sales cart, upfront stock validation (atomic failure—no stock reduced if any item has insufficient stock), line and sale total calculation, stock deduction, and price-snapshotted sale recording.
- **View Previous Sales** (`FR-08`): Lists completed sales with Sale ID, date/time, processing staff member, itemized quantities/prices at time of sale, and total amount.

## Architecture Overview

```mermaid
flowchart TD
    P["Presentation Layer (PharmacyConsoleUI)"] --> C["Controller Layer (AuthControllers, MedicineController, SaleController)"]
    C --> S["Service Layer (AuthServices, MedicineService, SaleService)"]
    S --> R["Repository Interfaces (UserRepository, MedicineRepository, SaleRepository)"]
    R --> IM["In-Memory Storage (InMemoryUserRepository, InMemoryMedicineRepository, InMemorySaleRepository - ArrayList)"]
```

### Class Relationships

```mermaid
classDiagram
    class PharmacyConsoleUI {
        +start(Scanner)
    }
    class AuthControllers
    class MedicineController
    class SaleController
    class AuthServices {
        <<interface>>
    }
    class MedicineService {
        <<interface>>
    }
    class SaleService {
        <<interface>>
    }
    class UserRepository {
        <<interface>>
    }
    class MedicineRepository {
        <<interface>>
    }
    class SaleRepository {
        <<interface>>
    }
    class InMemoryUserRepository
    class InMemoryMedicineRepository
    class InMemorySaleRepository

    PharmacyConsoleUI --> AuthControllers
    PharmacyConsoleUI --> MedicineController
    PharmacyConsoleUI --> SaleController
    AuthControllers --> AuthServices
    MedicineController --> MedicineService
    SaleController --> SaleService
    AuthServices <|.. AuthServicesImpl
    MedicineService <|.. MedicineServiceImpl
    SaleService <|.. SaleServiceImpl
    AuthServicesImpl --> UserRepository
    MedicineServiceImpl --> MedicineRepository
    SaleServiceImpl --> MedicineRepository
    SaleServiceImpl --> UserRepository
    SaleServiceImpl --> SaleRepository
    UserRepository <|.. InMemoryUserRepository
    MedicineRepository <|.. InMemoryMedicineRepository
    SaleRepository <|.. InMemorySaleRepository
```

## Layer Responsibilities
- **Presentation (`ng.ourChemo.presentation`)**: `PharmacyConsoleUI` handles terminal prompts, menus, and formatted output. It communicates only with controllers using DTOs and holds zero business or storage logic.
- **Controllers (`ng.ourChemo.controllers`)**: `AuthControllers`, `MedicineController`, `SaleController`, and `GlobalExceptionHandler` accept request DTOs, delegate to service interfaces, and return response DTOs.
- **Services (`ng.ourChemo.services`)**: `AuthServicesImpl`, `MedicineServiceImpl`, and `SaleServiceImpl` enforce business rules (credential checks, stock validation, atomic multi-item deductions, price snapshots, and totals).
- **Repositories (`ng.ourChemo.data.repositories`)**: `UserRepository`, `MedicineRepository`, and `SaleRepository` define persistence contracts; `InMemoryUserRepository`, `InMemoryMedicineRepository`, and `InMemorySaleRepository` store data in `ArrayList` collections.
- **Models (`ng.ourChemo.data.models`)**: `User`, `Manufacturer`, `Medicine`, `SaleItem`, and `Sale`.
- **DTOs & Mappers (`ng.ourChemo.dtos`, `ng.ourChemo.utils`)**: Request/response DTOs prevent domain entities from leaking across layers and keep sensitive fields (such as passwords) out of responses.

## Exception Handling (`ng.ourChemo.exceptions`)
- `AuthenticationException`: Invalid login credentials or unauthenticated staff state.
- `MedicineNotFoundException`: Lookup or sale targeting an unknown medicine ID.
- `InsufficientStockException`: Requested sale quantity exceeds available stock (no stock is mutated).
- `ValidationException`: Missing, blank, or invalid inputs (e.g., non-positive quantity or price).

## Swapping In-Memory Storage for a Real Database (Future Phase)
Because services depend only on `UserRepository`, `MedicineRepository`, and `SaleRepository` interfaces (injected via Spring constructor DI), replacing the `ArrayList` stores with MongoDB or JDBC/JPA requires only implementing those repository interfaces (e.g., `MongoMedicineRepository` or `JdbcMedicineRepository`) and swapping the active `@Repository` bean—without changing services, controllers, DTOs, or the console UI.
