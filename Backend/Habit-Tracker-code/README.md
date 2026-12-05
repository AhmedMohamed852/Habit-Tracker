# Habit-Tracker Backend — Project Diagrams & Current State

> Architecture & codebase documentation reflecting the current implementation in `ahmed.com.springboot.habittracker`.

**Tech Stack:** Java 21 · Spring Boot 4.2.0 · Spring Data JPA (Hibernate) · PostgreSQL · MapStruct 1.5.5 · Lombok · Jakarta Validation

---

## 1. Layered Architecture Overview

> Note: The **Controller** and **Global Exception Handler (`@RestControllerAdvice`)** layers are not implemented yet. Currently, all business logic lives in the Service layer and below.

```mermaid
flowchart TD
    Client["Client / Future REST Controllers (Not Implemented Yet)"] -.-> DTOs

    subgraph DTOs["DTO Layer"]
        ReqDTOs["Request DTOs\n(UserDtoRequest, UserUpdateRequestDto,\nHabitDtoRequest, HabitUpdateRequestDto,\nHabitHistoryRequestDto)"]
        ResDTOs["Response DTOs\n(UserDtoResponse, HabitDtoResponse,\nHabitLogDtoResponse, HabitHistoryDtoResponse)"]
        BaseDTO["Base DTO\n(HabitLogDto - currently unused)"]
    end

    subgraph Services["Service Layer"]
        US["UserService\n(UserService_Impl)"]
        HS["HabitService\n(HabitServiceImpl)"]
        HLS["HabitLogService\n(HabitLogServiceImpl)"]
    end

    subgraph Mappers["MapStruct Mappers"]
        UM["UserMapper"]
        HM["HabitMapper"]
        HLM["HabitLogMapper"]
    end

    subgraph Exceptions["CustomExceptions"]
        RE["RuntimeException subclasses\n(UserNotFoundException, HabitNotFoundException,\nHabitLogNotFoundException, EmailAlreadyExistsException,\nUserNameAlreadyExistsException, DateNotValidException,\nIdIsNullFoundException, UserIdNotFoundException)"]
        IAE["IllegalArgumentException subclass\n(InvalidPageNumberException)"]
    end

    subgraph Repos["Repository Layer (Spring Data JPA)"]
        UR["User_Repo"]
        HR["Habit_Repo"]
        HLR["HabitLog_Repo"]
    end

    subgraph Model["Model / Entities"]
        BE["BaseEntity (MappedSuperclass)"]
        UE["User (table: users)"]
        HE["Habit (table: Habit)"]
        HLE["HabitLog"]
        HF["HabitFrequency (DAILY, WEEKLY)"]
    end

    DB[("PostgreSQL\nlocalhost:5432/habit_tracker\n(ddl-auto: create-drop)")]

    ReqDTOs --> Services
    Services --> ResDTOs
    Services --> Mappers
    Services -. throws .-> Exceptions
    HS -->|"getUserReferenceById (JPA Proxy)"| US

    US --> UR
    HS --> HR
    HLS --> HLR
    HLS --> HR

    UM -. maps .-> UE
    HM -. maps .-> HE
    HLM -. maps .-> HLE

    UR --> UE
    HR --> HE
    HLR --> HLE

    UE -- extends --> BE
    HE -- extends --> BE
    HLE -- extends --> BE
    HE --> HF

    Repos --> DB
```

---

## 2. Database Entity Relationship Diagram (ERD)

```mermaid
erDiagram
    USERS {
        bigint id PK "BaseEntity (IDENTITY)"
        string fullName "NOT NULL"
        string userName UK "NOT NULL, UNIQUE"
        string profilePicture
        string country "length 20"
        string email UK "NOT NULL, UNIQUE"
        string password "NOT NULL, length 255"
    }

    HABIT {
        bigint id PK "BaseEntity (IDENTITY)"
        string name "NOT NULL"
        string description
        date didLine "NOT NULL"
        enum frequency "NOT NULL (DAILY, WEEKLY)"
        boolean isActive "default true"
        bigint user_id FK "NOT NULL"
    }

    HABIT_LOG {
        bigint id PK "BaseEntity (IDENTITY)"
        date logDate "NOT NULL"
        boolean completed "default false"
        bigint habit_id FK "NOT NULL"
    }

    USERS ||--o{ HABIT : "owns (1:N, LAZY, Cascade ALL)"
    HABIT ||--o{ HABIT_LOG : "tracks (1:N, LAZY, Cascade ALL)"
```

---

## 3. Service, Mapper & Repository Dependency Map

```mermaid
flowchart LR
    subgraph UserModule["User Module"]
        U_Impl["UserService_Impl"]
        U_Map["UserMapper"]
        U_Repo["User_Repo"]
        U_Impl --> U_Map
        U_Impl --> U_Repo
    end

    subgraph HabitModule["Habit Module"]
        H_Impl["HabitServiceImpl"]
        H_Map["HabitMapper"]
        H_Repo["Habit_Repo"]
        H_Impl --> H_Map
        H_Impl --> H_Repo
        H_Impl -->|"getUserReferenceById(id)"| U_Impl
    end

    subgraph HabitLogModule["HabitLog Module"]
        HL_Impl["HabitLogServiceImpl"]
        HL_Map["HabitLogMapper"]
        HL_Repo["HabitLog_Repo"]
        HL_Impl --> HL_Map
        HL_Impl --> HL_Repo
        HL_Impl --> H_Map
        HL_Impl --> H_Repo
    end
```

---

## 4. Key Execution Flows

### 4.1 Create Habit Flow (`getReferenceById` Proxy Pattern)

```mermaid
sequenceDiagram
    participant Caller
    participant HS as HabitServiceImpl
    participant US as UserService_Impl
    participant HM as HabitMapper
    participant HR as Habit_Repo
    participant DB as PostgreSQL

    Caller->>HS: createHabit(HabitDtoRequest)
    alt user_id is null
        HS-->>Caller: throw UserNotFoundException
    end
    HS->>US: getUserReferenceById(user_id)
    Note over US: Calls userRepo.getReferenceById(id)\nReturns Hibernate Proxy without SELECT query
    US-->>HS: User proxy
    HS->>HM: toEntity(habitDtoRequest)
    HM-->>HS: Habit entity
    HS->>HS: habit.setUser(currentUser)
    HS->>HR: save(habit)
    HR->>DB: INSERT INTO Habit (..., user_id)
```

### 4.2 Toggle Today's Habit Log (`toggleLog`)

```mermaid
sequenceDiagram
    participant Caller
    participant HLS as HabitLogServiceImpl
    participant HR as Habit_Repo
    participant HLR as HabitLog_Repo
    participant DB as PostgreSQL

    Caller->>HLS: toggleLog(habitId)
    HLS->>HLS: validateId(habitId)
    HLS->>HR: findById(habitId)
    alt Habit not found
        HR-->>HLS: empty
        HLS-->>Caller: throw HabitNotFoundException
    end
    HR-->>HLS: Habit
    HLS->>HLR: findByHabitIdAndLogDate(habitId, today)
    alt Existing log found for today
        HLR-->>HLS: Optional(HabitLog)
        HLS->>HLS: habitLog.setCompleted(!habitLog.isCompleted())
        Note over HLS,DB: Hibernate Dirty Checking updates DB on commit (@Transactional)
    else No log for today
        HLR-->>HLS: Optional.empty()
        HLS->>HLS: new HabitLog(today, completed=true, habit)
        HLS->>HLR: save(habitLog)
        HLR->>DB: INSERT INTO habit_log
    end
```

### 4.3 Get Habit History (`getHabitHistory`)

```mermaid
sequenceDiagram
    participant Caller
    participant HLS as HabitLogServiceImpl
    participant HR as Habit_Repo
    participant HLR as HabitLog_Repo
    participant HM as HabitMapper
    participant HLM as HabitLogMapper

    Caller->>HLS: getHabitHistory(HabitHistoryRequestDto, page, habitId)
    HLS->>HLS: validateId(habitId) & validatePageNumber(page)
    HLS->>HR: findById(habitId)
    alt to < from
        HLS-->>Caller: throw DateNotValidException
    end
    HLS->>HLR: findAllByHabitIdAndLogDateBetween(habitId, from, to, Pageable(size=5))
    HLR-->>HLS: Page of HabitLog
    HLS->>HM: toDto_Response(habit)
    HLS->>HLM: map each HabitLog to HabitLogDtoResponse
    HLS-->>Caller: HabitHistoryDtoResponse(habitDto, Page of habitLogDto)
```

---

## 5. Package & Implementation Status

| Layer | Package | Implemented Components |
| :--- | :--- | :--- |
| **Entry Point** | `habittracker` | `HabitTrackerApplication` |
| **Entities & Enums** | `model.entity`, `model.enums` | `BaseEntity`, `User`, `Habit`, `HabitLog`, `HabitFrequency` |
| **Repositories** | `repository` | `User_Repo`, `Habit_Repo`, `HabitLog_Repo` |
| **Services** | `Service`, `Service.Service_Impl` | `UserService` / `UserService_Impl`, `HabitService` / `HabitServiceImpl`, `HabitLogService` / `HabitLogServiceImpl` |
| **Mappers** | `mapper` | `UserMapper`, `HabitMapper`, `HabitLogMapper` |
| **DTOs** | `dto.request`, `dto.response`, `dto.baseDto` | Request/Response DTOs for User, Habit, HabitLog, HabitHistory; `HabitLogDto` |
| **Exceptions** | `CustomExceptions` | 9 custom exception classes |
| **Controllers** | — | *Pending (not implemented yet)* |
| **Security / Advice** | — | *Pending (not implemented yet)* |
