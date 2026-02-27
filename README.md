# 🏥 MediFlow – Hospital Management System

MediFlow is a backend-driven Hospital Management System built using Spring Boot.
It provides RESTful APIs to manage patients, doctors, appointments, billing, and real-time event notifications using webhooks.

---

## 🚀 Features

- 👨‍⚕️ Patient Profile Management (CRUD)
- 🩺 Doctor Management System
- 📅 Appointment Scheduling & Rescheduling
- 💳 Billing & Payment Management
- 📄 Pagination Support (Spring Data JPA)
- 📝 Logging using Log4j2
- 📊 Monitoring using Spring Boot Actuator
- 🔔 Webhook Integration for real-time event notifications

---

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- REST APIs
- Log4j2
- Spring Boot Actuator
- Maven

---

## 🏗 Architecture Overview

Client → Controller → Service → Repository → Database

Webhook Producer:
Appointment Created → Event Trigger → HTTP POST to External Webhook URL

---

## 📦 API Modules

### Patient APIs
- POST /patient
- GET /patient
- GET /patient/{id}
- PUT /patient/{id}
- DELETE /patient/{id}

### Doctor APIs
- POST /doctor
- GET /doctor
- PUT /doctor/{id}
- DELETE /doctor/{id}

### Appointment APIs
- POST /appointment
- GET /appointment
- PUT /appointment/{id}
- DELETE /appointment/{id}

### Billing APIs
- POST /bill
- GET /bill
- PUT /bill/{id}
- DELETE /bill/{id}

---

## 📊 Pagination

Implemented using:
- Pageable Interface
- Page Object
- PagingAndSortingRepository

Improves performance when handling large datasets.

---

## 🔎 Monitoring & Logging

- Spring Boot Actuator endpoints
- Application health monitoring
- Log levels: INFO, DEBUG, ERROR
- Structured logging using Log4j2

---

## 🔔 Webhook Integration

MediFlow triggers webhook events for:
- New Appointment Booking
- Payment Completion

Used to notify external services via HTTP POST requests.

---

## 🧠 Key Learnings

- Layered Architecture Design
- JPA Entity Mapping & Relationships
- Pagination Implementation
- Logging & Monitoring in Production Systems
- Event-driven communication using Webhooks

---

## 👨‍💻 Author

Aayush Chauhan  
Java Backend Developer
