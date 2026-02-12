[![Java](https://img.shields.io/badge/Java-21-blue)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14+-blue)](https://www.postgresql.org/)
[![Security](https://img.shields.io/badge/Security-JWT-orange)]()
[![i18n](https://img.shields.io/badge/i18n-EN%20%7C%20UZ%20%7C%20RU-purple)]()
[![CI/CD](https://img.shields.io/badge/CI%2FCD-GitLab-red)](https://about.gitlab.com/)
[![Deploy](https://img.shields.io/badge/Deploy-systemd-lightgrey)]()
[![License](https://img.shields.io/badge/License-MIT-green)]()
![Architecture](https://img.shields.io/badge/Architecture-Clean%20Layered-black)
![Production Ready](https://img.shields.io/badge/Status-Production%20Ready-success)

# 🚀 Production-Backend-Starter

> **Minimal, extensible Spring Boot backend starter**  
> **Kengaytirish uchun tayyorlangan minimal Spring Boot backend loyiha**

---

## 1. Project Overview | Loyiha haqida

### 🇬🇧 English

This project is a **minimal yet powerful Spring Boot backend starter** designed to help developers quickly start new
backend projects with a solid, production-ready foundation.

Instead of rewriting the same boilerplate code for every new project (authentication, error handling, validation,
security, API documentation, etc.), this repository provides a **clean starting point** that can be easily extended as
the project grows.

**Main goals:**

- [x] Save time at the beginning of development
- [x] Enforce good backend architecture practices
- [x] Provide a scalable base for future features

### 🇺🇿 O‘zbek

Bu loyiha — **minimal, lekin kuchli Spring Boot backend starter** bo‘lib, yangi backend loyihalarni tez va to‘g‘ri
boshlash uchun mo‘ljallangan.

Har bir yangi loyihada qayta-qayta yoziladigan kodlar (authentication, error handling, validation, security, API
documentation va boshqalar) o‘rniga, bu repository **tayyor va toza asos** taqdim etadi.

**Asosiy maqsadlar:**

- [x] Development boshida vaqtni tejash
- [x] Backend arxitektura bo‘yicha to‘g‘ri yondashuv berish
- [x] Kelajakda funksiyalarni oson kengaytirish

---

## 2. Why this project exists | Nega bu loyiha yaratilgan

### 🇬🇧 English

Most backend projects start the same way:

- setting up Spring Security
- configuring JWT authentication
- creating global exception handlers
- defining API response standards
- adding Swagger
- preparing CI/CD for deployment

This project exists to **solve that repetition problem**.

👉 Clone the project, rename it, configure it — and immediately start working on business logic.

### 🇺🇿 O‘zbek

Ko‘pchilik backend loyihalar bir xil jarayon bilan boshlanadi:

- Spring Security sozlash
- JWT authentication qo‘shish
- Global exception handler yozish
- API response standartini belgilash
- Swagger qo‘shish
- CI/CD orqali deploy qilishga tayyorlash

Bu loyiha aynan **shu takrorlanishni yo‘qotish** uchun yaratilgan.

👉 Loyihani clone qilasiz, nomini o‘zgartirasiz, sozlaysiz — va darhol business logikaga o‘tasiz.

---

## 3. Features | Mavjud imkoniyatlar

### 🇬🇧 English

This starter project includes the most essential backend features:

- [x] Spring Boot 3.x
- [x] Spring Security
- [x] JWT Authentication
- [x] Global Exception Handling
- [x] Unified API Response Format
- [x] Validation (DTO-level)
- [x] Swagger / OpenAPI
- [x] PostgreSQL + JPA
- [x] Database seed (`data.sql`)
- [x] Full Internationalization (i18n) Support (EN / UZ / RU)
- [x] Captcha support
- [x] Ready for CI/CD deployment
- [x] DEV / PROD Environment Separation
- [x] Secure Configuration via CI/CD Variables


> The project is intentionally kept **minimal**, so you can extend it based on your needs.

### 🇺🇿 O‘zbek

Bu starter loyihada backend uchun eng zarur funksiyalar mavjud:

- [x] Spring Boot 3.x
- [x] Spring Security
- [x] JWT Authentication
- [x] Global Exception Handling
- [x] Yagona API Response formati
- [x] Validation (DTO darajasida)
- [x] Swagger / OpenAPI
- [x] PostgreSQL + JPA
- [x] Database seed (`data.sql`)
- [x] To‘liq ko‘p tilli qo‘llab-quvvatlash (EN / UZ / RU)
- [x] Captcha qo‘llab-quvvatlash
- [x] CI/CD orqali deploy qilishga tayyor
- [x] DEV / PROD muhitlarini ajratish
- [x] CI/CD orqali xavfsiz konfiguratsiya boshqaruvi

> Loyiha ataylab **minimal** qilingan — ehtiyojga qarab kengaytirish oson.

---

## 4. How to rename the project | Loyihani nomlash

This project is intended to be reused as a base for new projects.  
Before starting development, you should **rename the project properly**.

Bu loyiha yangi loyihalar uchun asos sifatida ishlatiladi.  
Ishni boshlashdan oldin **loyiha nomini to‘g‘ri sozlash** tavsiya etiladi.

---

### 4.1 Update `pom.xml`

#### 🇬🇧 English

Edit the following fields in `pom.xml`:

```xml

<artifactId>project-name</artifactId>
<name>Project Name</name>
<description>Project description</description>
```

Replace them with your actual project name and description.

#### 🇺🇿 O‘zbek

pom.xml faylida quyidagi maydonlarni o‘zgartiring:

```xml

<artifactId>project-name</artifactId>
<name>Project Name</name>
<description>Project description</description>
```

Ularni loyihangizning real nomi va tavsifi bilan almashtiring.

### 4.2 Update application.properties

#### 🇬🇧 English

Change the application name:

```
spring.application.name=project-name
```

#### 🇺🇿 O‘zbek

Ilova nomini yangilang:

```
spring.application.name=project-name
```

### 4.3 Rename base package

#### 🇬🇧 English

Rename the base package:

```
com.production_backend_starter → com.yourcompany.yourproject
```

Make sure all sub-packages are updated accordingly.

#### 🇺🇿 O‘zbek

Asosiy package nomini o‘zgartiring:

```
com.production_backend_starter → com.yourcompany.yourproject
```

Barcha ichki package’lar ham mos ravishda yangilansin.

### 4.4 Rename main application class

#### 🇬🇧 English

Rename the main Spring Boot class:

```
ProjectNameApplication.java
```

#### 🇺🇿 O‘zbek

Asosiy Spring Boot class nomini o‘zgartiring:

```
ProjectNameApplication.java
```

## 5. Run & Configuration | Ishga tushirish va sozlash

This section explains how to run the project locally and how to configure the most important settings.

Bu bo‘limda loyihani lokal muhitda ishga tushirish va asosiy sozlamalarni tushuntirib beriladi.

---

### 5.1 Prerequisites | Talablar

#### 🇬🇧 English

Make sure the following tools are installed on your machine:

- [ ] Java **21**
- [ ] Maven **3.9+**
- [ ] PostgreSQL **14+**
- [ ] Git

#### 🇺🇿 O‘zbek

Quyidagi vositalar kompyuteringizda o‘rnatilgan bo‘lishi kerak:

- [ ] Java **21**
- [ ] Maven **3.9+**
- [ ] PostgreSQL **14+**
- [ ] Git

---

### 5.2 Clone the project | Loyihani yuklab olish

#### 🇬🇧 English

Clone the repository from GitHub:

```bash
git clone https://github.com/your-username/project-name.git
cd project-name
```

#### 🇺🇿 O‘zbek

Loyihani GitHub’dan yuklab oling:

```bash
git clone https://github.com/your-username/project-name.git
cd project-name
```

### 5.3 Database configuration | Ma’lumotlar bazasini sozlash

#### 🇬🇧 English

Create a PostgreSQL database and update the database configuration in
`application.properties` (or `application.yml`):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/project_db
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
```

>⚠️ The project uses PostgreSQL-specific features such as pg_trgm extension, which is initialized in data.sql.

#### 🇺🇿 O‘zbek

PostgreSQL’da database yarating va
`application.properties` (or `application.yml`): faylida sozlang:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/project_db
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
```

>⚠️ Loyiha PostgreSQL’ga xos pg_trgm extension’dan foydalanadi. U data.sql orqali avtomatik yaratiladi.

### 5.4 Application configuration | Ilova sozlamalari

#### 🇬🇧 English

Main application configuration file:

```
src/main/resources/application.properties
```

Important configuration examples:

```properties
server.port=8080
server.servlet.context-path=/api
spring.application.name=project-name
jwt.secret=your-secret-key
jwt.expiration=86400000
```

#### 🇺🇿 O‘zbek

Asosiy konfiguratsiya fayli:

```
src/main/resources/application.properties
```

Muhim sozlamalar misoli:

```properties
server.port=8080
server.servlet.context-path=/api
spring.application.name=project-name
jwt.secret=your-secret-key
jwt.expiration=86400000
```

### 5.5 Run the application | Ilovani ishga tushirish

#### 🇬🇧 English

Run the project using Maven:

```bash
mvn clean spring-boot:run
```

Or build and run the JAR file:

```bash
mvn clean package
java -jar target/project-name.jar
```

#### 🇺🇿 O‘zbek

Loyihani Maven orqali ishga tushiring:

```bash
mvn clean spring-boot:run
```

Yoki JAR fayl yaratib ishga tushiring:

```bash
mvn clean package
java -jar target/project-name.jar
```

### 5.6 Verify application | Ilovani tekshirish

#### 🇬🇧 English

After successful startup, the application will be available at:

> http://localhost:8080/api

Swagger UI:

> http://localhost:8080/api/swagger-ui.html

#### 🇺🇿 O‘zbek

Ilova muvaffaqiyatli ishga tushgach, quyidagi manzilda mavjud bo‘ladi:

> http://localhost:8080/api

Swagger UI:

> http://localhost:8080/api/swagger-ui.html

### 5.7 Common issues | Ko‘p uchraydigan muammolar

#### 🇬🇧 English

❌ Database connection error
→ Check PostgreSQL is running and credentials are correct

❌ Port already in use
→ Change `server.port` in `application.properties`

#### 🇺🇿 O‘zbek

❌ Database bilan bog‘lanish xatosi
→ PostgreSQL ishlayotganini va login/parol to‘g‘riligini tekshiring

❌ Port band bo‘lsa
→ `application.properties` faylida `server.port` ni o‘zgartiring

## 6. Authentication & Security | Autentifikatsiya va Xavfsizlik

This section describes how authentication and authorization are implemented in the project.

Bu bo‘limda loyihada autentifikatsiya va avtorizatsiya qanday amalga oshirilgani tushuntiriladi.

---

### 6.1 Authentication overview | Autentifikatsiya haqida

#### 🇬🇧 English
The project uses **JWT (JSON Web Token)** based authentication with **Spring Security**.

Authentication flow:
- User sends login credentials
- Server validates credentials
- Server generates a JWT access token
- Client sends the token in the `Authorization` header for subsequent requests

#### 🇺🇿 O‘zbek
Loyiha **Spring Security** bilan birga **JWT (JSON Web Token)** asosida autentifikatsiyadan foydalanadi.

Autentifikatsiya oqimi:
- Foydalanuvchi login ma’lumotlarini yuboradi
- Server ma’lumotlarni tekshiradi
- Server JWT token yaratadi
- Keyingi so‘rovlar uchun client tokenni `Authorization` header’da yuboradi

---

### 6.2 Authorization header | Authorization sarlavhasi

#### 🇬🇧 English
JWT token must be sent in every protected request using the following header format:

```http
Authorization: Bearer <JWT_TOKEN>
```

#### 🇺🇿 O‘zbek

Himoyalangan endpoint’lar uchun JWT token quyidagi header orqali yuborilishi kerak:

```http
Authorization: Bearer <JWT_TOKEN>
```

6.3 Public and protected endpoints | Ochiq va yopiq endpoint’lar
#### 🇬🇧 English

Some endpoints are publicly accessible without authentication, while others are protected.

Examples of public endpoints:

```
/auth/**

/captcha/**

/region/select

/district/select

Swagger endpoints (/swagger-ui/**, /v3/api-docs/**)
```

All other endpoints require a valid JWT token.

#### 🇺🇿 O‘zbek

Ba’zi endpoint’lar autentifikatsiyasiz ochiq bo‘lib, qolganlari himoyalangan.

Ochiq endpoint’lar misoli:

```
/auth/**

/captcha/**

/region/select

/district/select

Swagger endpoints (/swagger-ui/**, /v3/api-docs/**)
```

Qolgan barcha endpoint’lar uchun yaroqli JWT token talab qilinadi.

### 6.4 JWT configuration | JWT sozlamalari
#### 🇬🇧 English

JWT-related settings are defined in application.properties:

```properties
jwt.secret=your-secret-key
jwt.expiration=86400000
```

`jwt.secret` – secret key used to sign tokens

`jwt.expiration` – token expiration time in milliseconds

> ⚠️ Never expose your real JWT secret in public repositories.

#### 🇺🇿 O‘zbek

JWT bilan bog‘liq sozlamalar application.properties faylida joylashgan:

```properties
jwt.secret=your-secret-key
jwt.expiration=86400000
```

`jwt.secret` – token imzolash uchun ishlatiladigan maxfiy kalit

`jwt.expiration` – token amal qilish muddati (millisekundda)

> ⚠️ Haqiqiy JWT secret’ni ochiq repository’da saqlamang.

### 6.5 Security configuration | Security sozlamalari
#### 🇬🇧 English

Spring Security is configured to:

* use stateless authentication

* disable session usage

* validate JWT tokens for each request

* restrict access based on authentication status

CSRF protection is disabled because the project uses token-based authentication.

#### 🇺🇿 O‘zbek

Spring Security quyidagicha sozlangan:

* stateless autentifikatsiya ishlatiladi

* session ishlatilmaydi

* har bir so‘rovda JWT token tekshiriladi

* kirish huquqi autentifikatsiya holatiga qarab belgilanadi

Token asosidagi autentifikatsiya sababli CSRF o‘chirib qo‘yilgan.

## 7. Error Handling Format | Xatoliklarni qayta ishlash formati

This section describes how errors are handled and returned in a unified format across the application.

Bu bo‘limda loyihada xatoliklar qanday uslubda qaytarilishi va ularning yagona formati tushuntiriladi.

### 7.1 Global exception handling | Global xatoliklarni tutish
#### 🇬🇧 English

The project uses a global exception handler based on @RestControllerAdvice.

All exceptions are intercepted in one place and returned to the client in a consistent API response format.
This approach makes error handling predictable and easy to manage on the frontend side.

#### 🇺🇿 O‘zbek

Loyihada global exception handler (@RestControllerAdvice) ishlatiladi.

Barcha xatoliklar bitta joyda ushlanadi va client’ga yagona API response formatda qaytariladi.
Bu frontend tomonda xatoliklarni boshqarishni ancha osonlashtiradi.

7.2 Unified error response structure | Yagona error response tuzilmasi
#### 🇬🇧 English

All error responses follow the same structure and are wrapped using a custom response object.

Typical error response fields:

* success – request result status

* status – HTTP status code

* code – internal application error code

* message – human-readable error message

* errors – optional list of field-level errors (for validation)

#### 🇺🇿 O‘zbek

Barcha xatolik javoblari bir xil strukturaga ega bo‘lib, maxsus response object orqali qaytariladi.

Error response tarkibi:

* success – so‘rov natijasi

* status – HTTP status kodi

* code – ilova ichki error kodi

* message – foydalanuvchi uchun tushunarli xabar

* errors – ixtiyoriy (validation xatoliklari uchun)

7.3 Validation errors | Validation xatoliklari
#### 🇬🇧 English

When DTO validation fails, the API returns a list of field-level errors.

Each validation error contains:

* key – field name

* message – validation message

#### 🇺🇿 O‘zbek

DTO validation’dan o‘tolmagan holatda API field-level xatoliklar ro‘yxatini qaytaradi.

Har bir validation xatoligi quyidagilardan iborat:

* key – maydon nomi

* message – xatolik sababi

### 7.4 Common error codes | Ko‘p ishlatiladigan error kodlar
#### 🇬🇧 English

The project uses custom error codes to distinguish different error cases.

Examples:

* 400100 – Validation error

* 400101 – Missing request parameter

* 400102 – Type mismatch

* 401000 – Unauthorized (JWT error)

* 403100 – Access denied

* 404100 – Endpoint not found

* 500100 – Internal server error

These codes help frontend applications handle errors more precisely.

#### 🇺🇿 O‘zbek

Loyihada turli xatoliklarni ajratish uchun custom error kodlardan foydalaniladi.

Misollar:

* 400100 – Validation xatosi

* 400101 – Majburiy parametr yo‘q

* 400102 – Parametr tipi noto‘g‘ri

* 401000 – Avtorizatsiya xatosi (JWT)

* 403100 – Ruxsat yo‘q

* 404100 – Endpoint topilmadi

* 500100 – Ichki server xatosi

Bu kodlar frontend’da xatoliklarni aniqroq boshqarishga yordam beradi.

### 7.5 HTTP status mapping | HTTP statuslar bilan moslash
#### 🇬🇧 English

Each exception is mapped to the appropriate HTTP status code:

* 400 – Bad Request

* 401 – Unauthorized

* 403 – Forbidden

* 404 – Not Found

* 415 – Unsupported Media Type

* 500 – Internal Server Error

#### 🇺🇿 O‘zbek

Har bir exception mos HTTP status kodi bilan qaytariladi:

* 400 – Noto‘g‘ri so‘rov

* 401 – Avtorizatsiya talab qilinadi

* 403 – Ruxsat berilmagan

* 404 – Topilmadi

* 415 – Media type qo‘llab-quvvatlanmaydi

* 500 – Server ichki xatosi

### 7.6 Benefits of this approach | Ushbu yondashuv afzalliklari
#### 🇬🇧 English

* Consistent API responses

* Easier frontend integration

* Centralized error handling

* Cleaner controller code

#### 🇺🇿 O‘zbek

* API javoblari bir xil formatda

* Frontend bilan ishlash oson

* Xatoliklar bitta joyda boshqariladi

* Controller kodlari toza bo‘ladi


## 8.Swagger & API Documentation | Swagger va API hujjatlari

This section explains how API documentation is generated and how Swagger is used in the project.

Bu bo‘limda loyihada API hujjatlari qanday yaratilgani va Swagger qanday ishlatilishi tushuntiriladi.

### 8.1 OpenAPI / Swagger overview | Swagger haqida
#### 🇬🇧 English

The project uses **Swagger (OpenAPI)** to automatically generate API documentation.

Swagger provides:

* interactive API documentation

* request/response examples

* ability to test endpoints directly from the browser

This makes it easier for developers and frontend teams to understand and use the API.

#### 🇺🇿 O‘zbek

Loyihada **Swagger (OpenAPI)** API hujjatlarini avtomatik yaratish uchun ishlatiladi.

Swagger quyidagi imkoniyatlarni beradi:

* interaktiv API hujjatlari

* request/response misollari

* endpoint’larni brauzer orqali sinab ko‘rish imkoniyati

Bu backend va frontend jamoalar uchun API bilan ishlashni osonlashtiradi.

## 8.2 Accessing Swagger UI | Swagger UI’ga kirish
#### 🇬🇧 English

After starting the application, Swagger UI is available at:

> http://localhost:8080/api/swagger-ui.html


Open this URL in your browser to explore and test all available endpoints.

#### 🇺🇿 O‘zbek

Ilova ishga tushgandan so‘ng Swagger UI quyidagi manzilda mavjud bo‘ladi:

> http://localhost:8080/api/swagger-ui.html


Brauzerda ushbu manzilni ochib, barcha endpoint’larni ko‘rish va sinash mumkin.

## 8.3 API grouping | API’larni guruhlash
#### 🇬🇧 English

Endpoints are grouped logically based on their functionality (e.g. authentication, users, reference data).

This grouping improves readability and navigation within Swagger UI.

#### 🇺🇿 O‘zbek

Endpoint’lar funksionalligiga qarab guruhlangan (masalan: autentifikatsiya, foydalanuvchilar, ma’lumotnomalar).

Bu Swagger UI ichida API’larni o‘qish va topishni osonlashtiradi.

## 8.4 Authorization in Swagger | Swagger’da avtorizatsiya
#### 🇬🇧 English

Swagger supports JWT authentication for protected endpoints.

To authorize:

1. Login using the authentication endpoint

2. Copy the returned JWT access token

3. Click Authorize in Swagger UI

4. Paste the token in the following format:

```text
Bearer <JWT_TOKEN>
```

After authorization, protected endpoints can be tested directly from Swagger.

#### 🇺🇿 O‘zbek

Swagger himoyalangan endpoint’lar uchun JWT avtorizatsiyasini qo‘llab-quvvatlaydi.

1. Avtorizatsiya qilish uchun:

2. Autentifikatsiya endpoint’i orqali login qiling

3. Qaytgan JWT tokenni nusxalab oling

4. Swagger UI’da Authorize tugmasini bosing

Tokenni quyidagi formatda kiriting:

```text
Bearer <JWT_TOKEN>
```


Shundan so‘ng yopiq endpoint’larni Swagger orqali sinab ko‘rish mumkin.

## 8.5 Public vs protected APIs | Ochiq va yopiq API’lar
#### 🇬🇧 English

Swagger clearly distinguishes between:

public APIs (no authentication required)

protected APIs (JWT token required)

This helps developers quickly understand which endpoints require authorization.

#### 🇺🇿 O‘zbek

Swagger’da quyidagilar aniq ajratilgan:

ochiq API’lar (autentifikatsiya talab qilinmaydi)

yopiq API’lar (JWT token talab qilinadi)

Bu qaysi endpoint’lar himoyalanganini tez tushunishga yordam beradi.

## 8.6 Benefits of Swagger integration | Swagger ishlatish afzalliklari
#### 🇬🇧 English

* No manual API documentation needed

* Always up-to-date with code changes

* Easier collaboration with frontend developers

* Faster onboarding for new team members

#### 🇺🇿 O‘zbek

* Qo‘lda API hujjati yozish shart emas

* Kod o‘zgarishi bilan hujjatlar avtomatik yangilanadi

* Frontend developerlar bilan ishlash osonlashadi

* Yangi jamoa a’zolari tezroq moslashadi

## 9. How to extend the project | Loyihani kengaytirish

This section explains how the project is structured and how it can be easily extended as your application grows.

Bu bo‘limda loyiha tuzilmasi va uni kelajakda qanday qilib oson kengaytirish mumkinligi tushuntiriladi.

### 9.1 Project structure overview | Loyiha tuzilmasi
#### 🇬🇧 English

The project follows a layered and modular architecture.

Typical package structure:

```text
controller   – REST controllers (API layer)
service      – business logic
repository   – data access layer
dto          – request/response DTOs
entity       – JPA entities
security     – security & JWT configuration
handler      – global exception handling
mapper       – MapStruct mappers
```


This structure keeps the codebase clean and easy to maintain.

#### 🇺🇿 O‘zbek

Loyiha qatlamli va modular arxitektura asosida qurilgan.

Odatdagi package tuzilmasi:

```text
controller   – REST controllers (API layer)
service      – business logic
repository   – data access layer
dto          – request/response DTOs
entity       – JPA entities
security     – security & JWT configuration
handler      – global exception handling
mapper       – MapStruct mappers
```


Bu tuzilma kodni toza va oson boshqariladigan qiladi.

### 9.2 Adding a new feature | Yangi funksiya qo‘shish
#### 🇬🇧 English

To add a new feature, follow these steps:

1. Create a new entity (if database interaction is required)

2. Create a repository interface

3. Implement business logic in a service class

4. Expose functionality via a controller

5. Add DTOs and validation rules if needed

This approach keeps responsibilities clearly separated.

#### 🇺🇿 O‘zbek

Yangi funksiya qo‘shish uchun quyidagi ketma-ketlik tavsiya etiladi:

1. Kerak bo‘lsa yangi entity yarating

2. Repository interface qo‘shing

3. Business logikani service qatlamida yozing

4. Controller orqali API endpoint oching

5. DTO va validation qoidalarini qo‘shing

Bu yondashuv mas’uliyatlarni aniq ajratib beradi.

### 9.3 Extending API endpoints | API endpoint’larni kengaytirish
#### 🇬🇧 English

All REST endpoints are located in the `controller` package.

When adding new endpoints:

* follow REST naming conventions

* keep controllers thin

* move business logic to services

This ensures consistency across the API.

#### 🇺🇿 O‘zbek

Barcha REST endpoint’lar `controller` package’da joylashgan.

Yangi endpoint qo‘shayotganda:

* REST naming qoidalariga amal qiling

* controller’larni imkon qadar yengil qoldiring

* business logikani service qatlamiga o‘tkazing

Bu API’da bir xillikni saqlaydi.

### 9.4 Adding validation | Validation qo‘shish
#### 🇬🇧 English

DTO-level validation is used throughout the project.

To add validation:

* annotate DTO fields using `@NotNull`, `@NotBlank`, `@Size`, etc.

* validation errors will be handled automatically by the global exception handler

#### 🇺🇿 O‘zbek

Loyihada validation asosan DTO darajasida ishlatiladi.

Validation qo‘shish uchun:

* DTO maydonlariga `@NotNull`, `@NotBlank`, `@Size` kabi annotatsiyalar qo‘llang

* validation xatoliklari avtomatik tarzda global exception handler orqali qaytariladi

### 9.5 Adding security rules | Xavfsizlik qoidalarini kengaytirish
#### 🇬🇧 English

Security rules are defined in the security configuration.

You can extend security by:

* adding role-based access control

* protecting specific endpoints

* customizing JWT claims

This allows flexible authorization strategies.

#### 🇺🇿 O‘zbek

Xavfsizlik qoidalari security konfiguratsiyada belgilanadi.

Quyidagilar orqali kengaytirish mumkin:

* rollar asosida ruxsat berish

* ayrim endpoint’larni cheklash

* JWT ichidagi claim’larni kengaytirish

Bu moslashuvchan avtorizatsiya strategiyalarini yaratishga imkon beradi.

### 9.6 Database changes & migrations | Database o‘zgarishlari
#### 🇬🇧 English

Database schema changes can be handled by:

* updating JPA entities

* adjusting `data.sql` for initial data

* optionally integrating a migration tool (Flyway or Liquibase)

This keeps database changes manageable as the project evolves.

#### 🇺🇿 O‘zbek

Database strukturasidagi o‘zgarishlar quyidagicha boshqarilishi mumkin:

* JPA entity’larni yangilash

* boshlang‘ich ma’lumotlar uchun `data.sql` ni moslash

* xohlasangiz Flyway yoki Liquibase qo‘shish

Bu database rivojlanishini nazorat ostida ushlab turadi.

### 9.7 General extension guidelines | Umumiy tavsiyalar
#### 🇬🇧 English

* Keep the project modular

* Avoid putting logic in controllers

* Reuse existing components

* Follow existing coding conventions

#### 🇺🇿 O‘zbek

* Loyihani modular holda rivojlantiring

* Controller ichiga logika yozmang

* Mavjud komponentlardan qayta foydalaning

* Mavjud kod uslubiga amal qiling

## 10. Internationalization (i18n) | Ko‘p tilli qo‘llab-quvvatlash

This project fully supports multilingual responses using Spring’s internationalization mechanism.

Bu loyiha Spring’ning i18n mexanizmi orqali to‘liq ko‘p tilli javoblarni qo‘llab-quvvatlaydi.

### 10.1 Supported languages | Qo‘llab-quvvatlanadigan tillar
#### 🇬🇧 English

The backend currently supports:

* English (en)

* Uzbek (uz)

* Russian (ru)

All API responses (including validation and security messages) are returned in the requested language.

#### 🇺🇿 O‘zbek

Backend hozirda quyidagi tillarni qo‘llab-quvvatlaydi:

* English (en)

* Uzbek (uz)

* Russian (ru)

Barcha API javoblari (validation va security xabarlar ham) so‘ralgan tilga mos ravishda qaytariladi.

### 10.2 How language is determined | Til qanday aniqlanadi
#### 🇬🇧 English

Language is determined using the `Accept-Language` HTTP header.

Example:

> Accept-Language: en

> Accept-Language: uz

> Accept-Language: ru


If no header is provided, the default locale is used.

#### 🇺🇿 O‘zbek

Til `Accept-Language` HTTP header orqali aniqlanadi.

Misol:

> Accept-Language: en

> Accept-Language: uz

> Accept-Language: ru> 


Agar header yuborilmasa, default til ishlatiladi.

### 10.3 Message files structure | Xabarlar fayllari tuzilmasi
#### 🇬🇧 English

Localized messages are stored in:

* `messages.properties` (default – English)

* `messages_uz.properties`

* `messages_ru.properties`

All message keys are shared across files, while values differ per language.

#### 🇺🇿 O‘zbek

Tarjima qilingan xabarlar quyidagi fayllarda saqlanadi:

* `messages.properties` (default – English)

* `messages_uz.properties`

* `messages_ru.properties`

Barcha tillarda key nomlari bir xil, faqat value’lar farq qiladi.

### 10.4 Message resolution in services | Service ichida xabar olish
#### 🇬🇧 English

The project uses a centralized utility (`messageUtil.getMessage(key)`) to retrieve localized messages.

Example:

```
messageUtil.getMessage("warning.forbidden");
```


This ensures:

* clean service layer

* no hardcoded messages

* consistent localization across the application

#### 🇺🇿 O‘zbek

Loyihada xabarlarni olish uchun markazlashgan util (messageUtil.getMessage(key)) ishlatiladi.

Misol:

```
messageUtil.getMessage("warning.forbidden");
```


Bu quyidagilarni ta’minlaydi:

* service qatlamida toza kod

* hardcode qilingan matn yo‘q

* butun loyihada bir xil localization mexanizmi

### 10.5 Validation message localization | Validation xabarlarini tarjima qilish
#### 🇬🇧 English

All validation messages use message keys instead of hardcoded text.

Example:

```
addConstraintViolation("{validation.file.not.empty}", context);
```


Validation responses are automatically returned in the correct language.

#### 🇺🇿 O‘zbek

Validation xabarlar hardcode matn o‘rniga message key orqali beriladi.

Misol:

```
addConstraintViolation("{validation.file.not.empty}", context);
```


Validation javoblari avtomatik ravishda so‘ralgan tilga mos holda qaytariladi.

### 10.6 Why this implementation matters | Nega bu muhim
#### 🇬🇧 English

This implementation ensures:

* Fully multilingual backend

* No hardcoded user-facing messages

* Easy addition of new languages

* Production-ready localization strategy

#### 🇺🇿 O‘zbek

Bu yondashuv quyidagilarni ta’minlaydi:

* To‘liq ko‘p tilli backend

* Foydalanuvchiga ko‘rinadigan matnlar hardcode emas

* Yangi tillarni oson qo‘shish

* Production darajasidagi localization strategiya

## 11. How to Easy Deploy to Server (CI/CD) | Serverga oson deploy qilish (CI/CD)
#### 🇬🇧 English

This project includes a ready-to-use CI/CD setup based on **GitLab Runner** and **systemd services**.

#### 🇺🇿 O‘zbek

Ushbu loyiha **GitLab Runner** va **systemd service** asosida tayyor CI/CD mexanizmiga ega.

#### 🇬🇧 English

The deployment strategy is:

* simple

* secure

* environment-based (DEV / PROD)

* production-ready

#### 🇺🇿 O‘zbek

Deploy strategiyasi:

* sodda

* xavfsiz

* muhitga ajratilgan (DEV / PROD)

* production darajasiga tayyor

### 11.1 Deployment Architecture | Deploy arxitekturasi
#### 🇬🇧 English

The deployment flow works as follows:

1. GitLab Runner is installed and connected to the server.

2. Environment-specific `application.properties` files are stored securely in GitLab CI/CD Variables.

3. During the build stage:

   * The correct properties file is injected.

   * Maven builds the JAR file.

4. During the deploy stage:

    * The related systemd service is restarted.

    * The new JAR version starts automatically.

5. Logs can be monitored via pipeline jobs.

#### 🇺🇿 O‘zbek

Deploy jarayoni quyidagicha ishlaydi:

1. GitLab Runner serverga o‘rnatilgan va bog‘langan bo‘ladi.

2. Har bir muhit uchun (DEV / PROD) application.properties GitLab CI/CD Variables’da saqlanadi.

3. Build bosqichida:

    * Kerakli properties fayl project ichiga joylanadi.

    * Maven orqali JAR fayl build qilinadi.

4. Deploy bosqichida:

    * Mos systemd service restart qilinadi.

    * Yangi JAR avtomatik ishga tushadi.

5. Loglarni pipeline orqali kuzatish mumkin.

### 11.2 CI/CD Stages | CI/CD bosqichlari
#### 🇬🇧 English

The pipeline contains three main stages:

* `build`

* `deploy`

* `log`

* **Build** runs automatically when pushing to the branch.

* **Deploy** is configured as manual for safety.

* **Log** allows real-time monitoring.

🇺🇿 O‘zbek

Pipeline 3 ta asosiy bosqichdan iborat:

* `build`

* `deploy`

* `log`

* **Build** branch’ga push qilinganda avtomatik ishlaydi.

* **Deploy** xavfsizlik uchun manual qilingan.

* **Log** real vaqt rejimida kuzatish imkonini beradi.

### 11.3 Environment-Based Build Strategy | Muhitga ajratilgan build strategiyasi
#### 🇬🇧 English

The project separates environments by branch:

* `dev` branch → DEV environment

* `main` branch → PROD environment

Each environment:

* uses its own properties variable

* uses its own GitLab Runner tag

* restarts its own systemd service

This guarantees full isolation between DEV and PROD.

#### 🇺🇿 O‘zbek

Loyihada muhitlar branch asosida ajratilgan:

* `dev` branch → DEV muhit

* `main` branch → PROD muhit

Har bir muhit:

* alohida properties variable’dan foydalanadi

* alohida GitLab Runner tag’iga ega

* o‘z systemd service’ini restart qiladi

Bu DEV va PROD’ni to‘liq ajratib turadi.

### 11.4 Secure Configuration Handling | Xavfsiz konfiguratsiya boshqaruvi
#### 🇬🇧 English

Sensitive configuration is not stored inside the repository.

Instead:

* Real `application.properties` content is stored in GitLab CI/CD Variables.

* During build, it is injected into the project:

```bash
cat "$APPLICATION_PROD_PROPERTIES" > src/main/resources/application.properties
```

This ensures:

* no secrets inside GitHub

* secure production credentials

* clean repository

#### 🇺🇿 O‘zbek

Maxfiy konfiguratsiyalar repository ichida saqlanmaydi.

Buning o‘rniga:

* Haqiqiy `application.properties` GitLab CI/CD Variables’da saqlanadi.

* Build jarayonida project ichiga joylanadi:

```bash
cat "$APPLICATION_PROD_PROPERTIES" > src/main/resources/application.properties
```

Bu quyidagilarni ta’minlaydi:

* GitHub’da maxfiy ma’lumot yo‘q

* Production kalitlar xavfsiz

* Repository toza

### 11.5 systemd Service Setup | systemd service sozlash
#### 🇬🇧 English

After building the JAR file, a systemd service is created on the server.

Example path:

```text 
/etc/systemd/system/project-name.service
```

Example service file:

```
[Unit]
Description=Project Name Backend
After=network.target

[Service]
User=ubuntu
WorkingDirectory=/home/ubuntu/project-name
ExecStart=/usr/bin/java -jar project-name.jar
Restart=always

[Install]
WantedBy=multi-user.target
```

Then run:

```bash 
sudo systemctl daemon-reload
sudo systemctl enable project-name
sudo systemctl start project-name
```


This guarantees:

* automatic start on reboot

* background execution

* controlled restart via systemctl

#### 🇺🇿 O‘zbek

JAR build qilingandan so‘ng serverda systemd service yaratiladi.

Service joylashuvi:

```text 
/etc/systemd/system/project-name.service
```

Service fayl namunasi:

```
[Unit]
Description=Project Name Backend
After=network.target

[Service]
User=ubuntu
WorkingDirectory=/home/ubuntu/project-name
ExecStart=/usr/bin/java -jar project-name.jar
Restart=always

[Install]
WantedBy=multi-user.target
```

Keyin quyidagilar bajariladi:

```bash 
sudo systemctl daemon-reload
sudo systemctl enable project-name
sudo systemctl start project-name
```

Bu quyidagilarni ta’minlaydi:

* server qayta ishga tushganda avtomatik start

* background rejimda ishlash

* systemctl orqali boshqarish

### 11.6 Manual Deployment Strategy | Manual deploy strategiyasi
#### 🇬🇧 English

The deploy stage is configured as:

* `when: manual`

This means:

* Build runs automatically

* Production deployment requires manual approval

This prevents accidental deployments to production.

#### 🇺🇿 O‘zbek

Deploy bosqichi quyidagicha sozlangan:

* `when: manual`

Bu degani:

* Build avtomatik ishlaydi

* Production deploy qo‘lda tasdiqlanadi

Bu tasodifiy production deploy’larni oldini oladi.

### 11.7 Log Monitoring | Loglarni kuzatish
#### 🇬🇧 English

Application logs can be monitored using:

```bash 
sudo journalctl -fu <SERVICE_NAME>
```

CI pipeline also includes log jobs for quick monitoring.

#### 🇺🇿 O‘zbek

Ilova loglarini quyidagicha kuzatish mumkin:

```bash 
sudo journalctl -fu <SERVICE_NAME>
```

Pipeline ichida ham log ko‘rish uchun alohida job mavjud.

## ⭐ Contributing | Hissa qo‘shish
#### 🇬🇧 English

Contributions are welcome and appreciated.

If you would like to contribute:

1. Fork the repository

2. Create a new branch

3. Implement your feature or fix

4. Follow existing coding conventions

5. Submit a Pull Request

Please ensure:

* clean and readable code

* no hardcoded secrets

* consistent naming conventions

* meaningful commit messages

This project is designed to grow and improve with community support.

#### 🇺🇿 O‘zbek

Hissa qo‘shish xush kelibsiz va qadrlanadi.

Agar loyihaga hissa qo‘shmoqchi bo‘lsangiz:

1. Repository’ni fork qiling

2. Yangi branch yarating

3. O‘z funksiyangiz yoki tuzatishingizni yozing

4. Mavjud kod uslubiga amal qiling

5. Pull Request yuboring

Quyidagilarga e’tibor bering:

* Toza va tushunarli kod

* Maxfiy ma’lumotlar hardcode qilinmasin

* Naming qoidalariga rioya qiling

* Ma’noli commit xabarlar yozing

Bu loyiha jamoaviy rivojlanish uchun ochiq.

## 📄 License | Litsenziya
#### 🇬🇧 English

This project is open-source and can be used as a backend starter template.

You may:

* use it in personal projects

* use it in commercial projects

* modify and extend it

Please choose and attach an appropriate open-source license (e.g., MIT, Apache 2.0).

#### 🇺🇿 O‘zbek

Ushbu loyiha open-source bo‘lib, backend starter template sifatida ishlatilishi mumkin.

Siz:

* shaxsiy loyihalarda foydalanishingiz mumkin

* tijorat loyihalarda ishlatishingiz mumkin

* o‘zgartirishingiz va kengaytirishingiz mumkin

Mos open-source litsenziya (masalan: MIT, Apache 2.0) qo‘shish tavsiya etiladi.

## 👤 Author | Muallif
#### 🇬🇧 English

Developed and maintained by:

Yunus Boliyev
Backend Developer 
Java & Spring Boot

GitHub: https://github.com/YunusBoliyev

LinkedIn: https://www.linkedin.com/in/yunus-boliyev

#### 🇺🇿 O‘zbek

Loyiha muallifi:

Yunus Boliyev
Backend Developer
Java & Spring Boot

GitHub: https://github.com/YunusBoliyev

LinkedIn: https://www.linkedin.com/in/yunus-boliyev

## 📌 Project Philosophy | Loyiha falsafasi
#### 🇬🇧 English

This project is built with the following principles:

* Simplicity over complexity

* Clean architecture

* Security by default

* Environment separation (DEV / PROD)

* Production-ready foundation

* Extensibility without breaking structure

It is not just a CRUD template — it is a structured backend foundation designed for real-world applications.

#### 🇺🇿 O‘zbek

Ushbu loyiha quyidagi tamoyillar asosida yaratilgan:

* Soddalik murakkablikdan ustun

* Toza arxitektura

* Default xavfsizlik

* DEV / PROD muhitlarini ajratish

* Production darajasidagi poydevor

* Tuzilmani buzmasdan kengaytirish imkoniyati

Bu oddiy CRUD shablon emas — bu real loyihalar uchun mo‘ljallangan strukturali backend asosidir.