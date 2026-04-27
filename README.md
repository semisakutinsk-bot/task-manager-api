# Task Manager REST API

REST API для управления задачами с авторизацией на основе JWT.

Проект реализован на Spring Boot и предназначен для создания, хранения и управления задачами пользователей.

---

## 1. Функциональность

- Регистрация пользователя  
- Авторизация (JWT токен)  
- Защищённые endpoints  
- Создание задач  
- Получение списка задач  
- Обновление задач  
- Удаление задач  
- Разделение задач по пользователям  

---

## 2. Технологии

- Java 17+  
- Spring Boot  
- Spring Security  
- JWT (JSON Web Token)  
- Spring Data JPA  
- PostgreSQL  
- Maven  

---

## 3. Установка и запуск

### 3.1 Клонировать репозиторий
git clone https://github.com/your-username/task-manager-rest-api.git

### 3.2 Создать базу данных
CREATE DATABASE taskdb;

### 3.3 Настроить application.properties

spring.datasource.url=jdbc:postgresql://localhost:5432/taskdb  
spring.datasource.username=postgres  
spring.datasource.password=your_password  

spring.jpa.hibernate.ddl-auto=update  
spring.jpa.show-sql=true  
spring.jpa.properties.hibernate.format_sql=true  
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect  

server.port=8080  

### 3.4 Запустить приложение
mvn spring-boot:run  

---

## 4. Аутентификация

API использует JWT.

### 4.1 Регистрация
POST /auth/register

### 4.2 Логин (получение токена)
POST /auth/login

---

## 5. Примеры запросов

### 5.1 Создать задачу
POST /tasks  
Authorization: Bearer <token>  
Content-Type: application/json  

{
  "title": "Buy groceries",
  "description": "Milk, eggs, bread"
}

### 5.2 Получить задачи
GET /tasks  
Authorization: Bearer <token>

### 5.3 Обновить задачу
PUT /tasks/{id}  
Authorization: Bearer <token>

### 5.4 Удалить задачу
DELETE /tasks/{id}  
Authorization: Bearer <token>

---

## 6. Безопасность

- Все endpoints /tasks/** защищены JWT  
- Доступ только после аутентификации
