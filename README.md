# Habit Tracker

تطبيق Backend لتتبع العادات اليومية الشخصية (صلاة، مذاكرة، جيم، قرآن) — يسجل المستخدم عاداته، ويتابع إنجازه اليومي ويستعرض سجل التقدم (History) ضمن نطاق زمني محدد. مشروع تعليمي شخصي، منفصل تماماً عن مشاريع العمل، لتطبيق مفاهيم Software Engineering وArchitecture بشكل عملي.

## Tech Stack
- Java 21, Spring Boot 4.2.0
- PostgreSQL (Local instance)
- Spring Data JPA / Hibernate
- MapStruct, Lombok, Jakarta Validation

## ERD

**User (`users`)**
- `id`, `full_name`, `user_name`, `profile_picture`, `country`, `email`, `password`

**Habit (`Habit`)**
- `id`, `user_id` (FK), `name`, `description`, `did_line`, `frequency` (`DAILY` / `WEEKLY`), `is_active`

**HabitLog (`habit_log`)**
- `id`, `habit_id` (FK), `log_date`, `completed`

**العلاقات:**
```text
User (1) ──── (N) Habit
Habit (1) ──── (N) HabitLog
```

## How to Run
1. تأكد من تشغيل PostgreSQL محلياً وإنشاء قاعدة بيانات باسم `habit_tracker`.
2. راجع إعدادات الاتصال في `Backend/Habit-Tracker-code/src/main/resources/application.yml` (datasource + JPA).
3. من داخل مجلد `Backend/Habit-Tracker-code` شغّل:
   ```bash
   ./mvnw spring-boot:run
   ```

## Project Structure

```text
Backend/Habit-Tracker-code/src/main/java/ahmed/com/springboot/habittracker/
│
├── Controller/
│   ├── AuthController.java        # /auth/register, /auth/login
│   ├── UserController.java
│   ├── HabitController.java
│   └── HabitLogController.java
│
├── Service/
│   ├── AuthService.java
│   ├── UserService.java
│   ├── HabitService.java
│   ├── HabitLogService.java
│   └── Service_Impl/
│       ├── AuthServiceImpl.java
│       ├── UserService_Impl.java
│       ├── HabitServiceImpl.java
│       └── HabitLogServiceImpl.java
│
├── repository/
│   ├── User_Repo.java
│   ├── Habit_Repo.java
│   └── HabitLog_Repo.java
│
├── model/
│   ├── entity/
│   │   ├── BaseEntity.java
│   │   ├── User.java
│   │   ├── Habit.java
│   │   └── HabitLog.java
│   └── enums/
│       └── HabitFrequency.java
│
├── dto/
│   ├── request/
│   │   ├── UserCreateRequestDto.java
│   │   ├── UserUpdateRequestDto.java
│   │   ├── LoginRequestDto.java
│   │   ├── HabitCreateRequestDto.java
│   │   ├── HabitUpdateRequestDto.java
│   │   └── HabitHistoryRequestDto.java
│   └── response/
│       ├── UserDtoResponse.java
│       ├── HabitDtoResponse.java
│       ├── HabitLogDtoResponse.java
│       ├── HabitHistoryDtoResponse.java
│       └── PageResponse.java
│
├── mapper/
│   ├── UserMapper.java
│   ├── HabitMapper.java
│   └── HabitLogMapper.java
│
└── CustomExceptions/
    ├── GlobalExceptionHandler.java
    └── ... (Custom Exception classes)
```

هذا التقسيم تطبيق مباشر لـ **Layered Architecture**: كل package مسؤول عن طبقة واحدة فقط، ولا يختلط مع مسؤولية طبقة أخرى (مثلاً: الـ `Controller` لا يحتوي منطق عمل، والـ `repository` لا يعرف شيئاً عن HTTP). الـ `mapper` (عبر MapStruct) مسؤوليته تحويل البيانات بين `entity` و `dto` ويُستخدم من داخل الـ `Service`، ليبقى الـ Controller خفيفاً ومنفصلاً عن تفاصيل التحويل.

## API Endpoints

### Auth
| Method | Endpoint | Body / Params | Response |
|---|---|---|---|
| POST | `/api/v1/auth/register` | Body: `UserCreateRequestDto` (`{fullName, userName, email, password}`) | `201 Created` + `Location` header |
| POST | `/api/v1/auth/login` | Body: `LoginRequestDto` (`{userName, password}`) | `200 OK` (`UserDtoResponse`) |

### Users
| Method | Endpoint | Body / Params | Response |
|---|---|---|---|
| GET | `/api/v1/users/{userId}` | - | `200 OK` (`UserDtoResponse`) |
| PUT | `/api/v1/users/{userId}` | Body: `UserUpdateRequestDto` | `200 OK` (`UserDtoResponse`) |
| DELETE | `/api/v1/users/{userId}` | - | `204 No Content` |

### Habits
| Method | Endpoint | Body / Params | Response |
|---|---|---|---|
| POST | `/api/v1/users/{userId}/habits` | Body: `HabitCreateRequestDto` | `201 Created` + `Location` header |
| GET | `/api/v1/users/{userId}/habits/{habitId}` | - | `200 OK` (`HabitDtoResponse`) |
| GET | `/api/v1/users/{userId}/habits` | Query Param: `page` (1-based) | `200 OK` (`PageResponse<HabitDtoResponse>`) |
| PUT | `/api/v1/users/{userId}/habits/{habitId}` | Body: `HabitUpdateRequestDto` | `200 OK` (`HabitDtoResponse`) |
| DELETE | `/api/v1/users/{userId}/habits/{habitId}` | - | `204 No Content` |

### Habit Logs
| Method | Endpoint | Body / Params | Response |
|---|---|---|---|
| POST (toggle) | `/api/v1/habits/{habitId}/logs` | - | `200 OK` |
| GET | `/api/v1/habits/{habitId}/logs` | Query Param: `page` (1-based) | `200 OK` (`PageResponse<HabitLogDtoResponse>`) |
| GET (history) | `/api/v1/habits/{habitId}/logs/history` | Query Params: `page`, `from`, `to` (`@ModelAttribute HabitHistoryRequestDto`) | `200 OK` (`HabitHistoryDtoResponse`) |
| DELETE | `/api/v1/habits-log/{logId}` | - | `204 No Content` |

## Design Decisions

### 1. لماذا Auth في Controller منفصل عن User؟
لأن تسجيل الدخول والتسجيل لهما طبيعة مختلفة عن إدارة بيانات المستخدم من ناحية الصلاحيات والمسؤولية (SRP):
- `/api/v1/auth/**` سيظل بدون حماية (unprotected)
- `/api/v1/users/**` وباقي الموارد ستحتاج توكن عند الوصول لمرحلة الـ Security

### 2. لماذا Register يرجع 201 و Login يرجع 200؟
- Register ينشئ resource جديد (مستخدم)، فـ `201 Created` + `Location` header مناسبان.
- Login لا ينشئ resource جديد، فقط يتحقق من هوية موجودة، لذلك `200 OK`.

### 3. لماذا لا يوجد Roles/Admin؟
المشروع مخصص للاستخدام الشخصي، والصلاحية مبنية على الملكية (ownership-based عبر `findByIdAndUserId`) بدلاً من الأدوار (role-based).

### 4. لماذا `userId` كـ PathVariable وليس من التوكن؟
هذا قرار مؤقت لحين الوصول لمرحلة الـ Spring Security، حيث سيُستبدل بـ `@AuthenticationPrincipal` المستخرج من الـ JWT token.

### 5. لماذا حجم الصفحة (page size) ثابت من السيرفر ومغلّف بـ `PageResponse<T>`؟
- تثبيت حجم الصفحة (`5`) في طبقة الـ Service يمنع إساءة الاستخدام (مثل طلب آلاف السجلات دفعة واحدة) ويحافظ على أداء متوقع.
- استخدام `PageResponse<T>` بدلاً من إرجاع `Page<T>` مباشرةً يعطي العقد (API contract) شكلاً نظيفاً ومستقراً للـ Frontend بعيداً عن التفاصيل الداخلية لـ Spring Data.

## Known Limitations & Future Plans
- **Ownership validation:** ميثود `deleteHabit` في `HabitServiceImpl` وكذلك عمليات `HabitLogServiceImpl` (`toggleLog`, `getLogsByHabitId`, `getHabitHistory`, `deleteLog`) لا تتحقق حالياً من ملكية المستخدم (`userId`) — تم تأجيلها عمداً لمرحلة إضافة Spring Security.
- **Security:** كلمات المرور مخزنة حالياً بدون تشفير لحين دمج Spring Security و `BCrypt` و JWT.
- **Future Plans:** إضافة حساب الـ Streaks والإحصائيات، وملف `docker-compose.yml` لتشغيل قاعدة البيانات بسهولة.
