# FPV Parts REST API

## Опис
Простий RESTful сервер для роботи з базою даних FPV-запчастин(польотні контролери, мотори, камери, рами, пропелери та ін.)  
Сервер побудовано на **Java 17 + Spring Boot 3 + H2 Database + JPA**.

---

## Запуск
1. Запустити проєкт через Maven:
```
mvn spring-boot:run
```
Сервер буде доступний на `http://localhost:8080`.

2. Перевірити дані:
```
http://localhost:8080/api/parts?page=0&size=5&sort=id,asc
```

---

## API
Пошук і фільтрація
GET /api/parts?category=КАМЕРА
GET /api/parts?brand=GEPRC
GET /api/parts?q=frame
GET /api/parts?lowStock=true&threshold=5

Отримати товар
GET /api/parts/{id}

Створити товар
POST /api/parts
Content-Type: application/json

{
  "sku": "08-0000",
  "name": "Test Prop",
  "brand": "Gemfan",
  "category": "ПРОПЕЛЕР",
  "price": 100.00,
  "stockQty": 10,
  "weightGrams": 2
}

Оновити товар
PUT /api/parts/{id}

Видалити товар
DELETE /api/parts/{id}

---

## База даних
- Використовується **H2 (in-memory)**.  
- Консоль доступна: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)  
- JDBC URL: `jdbc:h2:mem:todo-db`  
- User: `sa`  
- Password: (порожньо)



