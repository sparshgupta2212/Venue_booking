# Features & Docker Setup Documentation  
## Sport Venue Booking System

This document describes the **features of the project** and **how to run it using Docker**.

---

## Project Features

### Venue Management
- Add a sports venue
- View all venues
- View venue details by ID
- Delete a venue

Each venue includes:
- Name
- Location
- Sport type
- Capacity

---

### Slot Management
- Create time slots for a venue
- Prevent overlapping slots for the same venue
- Each slot belongs to exactly one venue

Rules:
- End time must be greater than start time
- Overlapping slots are not allowed for a venue

---

### Availability Check
- Fetch available slots based on:
  - Sport type
  - Time range
- Only unbooked slots are returned

Optimized using:
- Database indexes
- `isBooked` flag in slots table

---

### Booking Management
- Book a slot safely
- Cancel an existing booking
- Prevent double booking

Safety ensured using:
- Database unique constraint on slot
- Transaction management

---

### Database Design
- Normalized relational schema (1NF)
- Entity relationships:
  - Venue → Slot (One-to-Many)
  - Slot → Booking (One-to-One)

**Schema Name:** `Sport_Booking_Schema`  

**Schema Diagram:**  
The database schema diagram is attached above as **Sport_Booking_Schema_Image**.

---

### Technical Features
- REST APIs using Spring Boot
- DTO‑based request validation
- Global exception handling
- Swagger UI for API testing
- Dockerized deployment

---

## How to Run the Project Using Docker

### Prerequisites
Make sure you have:
- Java 21
- Maven
- Docker Desktop (running)

### Build and Run
Make sure to run these command to start the application on port 8080 using docker

mvn install
docker compose up --build

after above command the application will be available at port 8080 and swagger ui page will be on localhost:8080/swager-ui/index.html