# SendIt - Logistics Order Management System

A simplified backend system for managing logistics orders/shipments with status tracking and history maintenance.

## Features

- ✅ Create new orders with customer details and addresses
- ✅ View all orders and retrieve individual order details
- ✅ Update order status with validation for logical progression
- ✅ Maintain and track complete status history with timestamps
- ✅ REST APIs with Swagger/OpenAPI documentation
- ✅ MySQL database for persistence
- ✅ Clean layered architecture (Controller → Service → Repository)
- ✅ Comprehensive error handling and validation

## Tech Stack

- **Language**: Java 21
- **Framework**: Spring Boot 4.0.5
- **Database**: MySQL
- **Build Tool**: Maven
- **API Documentation**: Swagger/OpenAPI 3.0
- **ORM**: Hibernate JPA
- **Validation**: Jakarta Validation

## Prerequisites

- Java 21 or higher
- MySQL 8.0 or higher
- Maven 3.8.0 or higher

## Setup Instructions

## Setup

### 0. Copy the example properties file:
```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties
```

### 1. Create MySQL Database

Open MySQL client and execute:

```sql
CREATE DATABASE logistics_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. Configure Database Connection

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/logistics_db
spring.datasource.username=root
spring.datasource.password=yourpassword
```

Update the `username` and `password` according to your MySQL setup.

### 3. Build the Project

```bash
cd /home/adil/Desktop/sendit
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 5. Access Swagger UI

Open your browser and navigate to:

```
http://localhost:8080/swagger-ui.html
```

## API Endpoints

### Base URL: `/api/orders`

### 1. Create Order
**POST** `/api/orders`

**Request Body:**
```json
{
  "customerName": "John Doe",
  "senderAddress": "123 Sender Street, NY 10001",
  "deliveryAddress": "456 Receiver Avenue, LA 90001"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "customerName": "John Doe",
  "senderAddress": "123 Sender Street, NY 10001",
  "deliveryAddress": "456 Receiver Avenue, LA 90001",
  "currentStatus": "CREATED",
  "createdAt": "2026-04-23T10:30:00"
}
```

### 2. Get All Orders
**GET** `/api/orders`

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "customerName": "John Doe",
    "senderAddress": "123 Sender Street, NY 10001",
    "deliveryAddress": "456 Receiver Avenue, LA 90001",
    "currentStatus": "CREATED",
    "createdAt": "2026-04-23T10:30:00"
  }
]
```

### 3. Get Order by ID
**GET** `/api/orders/{id}`

**Example:** `GET /api/orders/1`

**Response (200 OK):**
```json
{
  "id": 1,
  "customerName": "John Doe",
  "senderAddress": "123 Sender Street, NY 10001",
  "deliveryAddress": "456 Receiver Avenue, LA 90001",
  "currentStatus": "CREATED",
  "createdAt": "2026-04-23T10:30:00"
}
```

**Error (404 Not Found):**
```json
{
  "status": 404,
  "message": "Order not found with id: 999",
  "timestamp": "2026-04-23T10:35:00"
}
```

### 4. Update Order Status
**PUT** `/api/orders/{id}/status`

**Example:** `PUT /api/orders/1/status`

**Request Body:**
```json
{
  "status": "PICKED_UP"
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "customerName": "John Doe",
  "senderAddress": "123 Sender Street, NY 10001",
  "deliveryAddress": "456 Receiver Avenue, LA 90001",
  "currentStatus": "PICKED_UP",
  "createdAt": "2026-04-23T10:30:00"
}
```

**Error (400 Bad Request) - Invalid Status Transition:**
```json
{
  "status": 400,
  "message": "Cannot transition from DELIVERED to IN_TRANSIT",
  "timestamp": "2026-04-23T10:35:00"
}
```

### 5. Get Order Status History
**GET** `/api/orders/{id}/history`

**Example:** `GET /api/orders/1/history`

**Response (200 OK):**
```json
[
  {
    "status": "CREATED",
    "changedAt": "2026-04-23T10:30:00"
  },
  {
    "status": "PICKED_UP",
    "changedAt": "2026-04-23T10:35:00"
  },
  {
    "status": "IN_TRANSIT",
    "changedAt": "2026-04-23T11:00:00"
  }
]
```

## Order Status Lifecycle

The following transitions are allowed:

```
CREATED
├─→ PICKED_UP (or CANCELLED)
   ├─→ IN_TRANSIT (or CANCELLED)
      ├─→ OUT_FOR_DELIVERY (or CANCELLED)
         ├─→ DELIVERED
            └─→ [Terminal State - No transitions allowed]

CANCELLED → [Terminal State - No transitions allowed]
```

## Error Handling

The API implements comprehensive error handling:

| Status Code | Scenario | Example |
|---|---|---|
| 400 Bad Request | Invalid input data or invalid status transition | Missing required field, invalid status transition |
| 404 Not Found | Order not found | Order ID doesn't exist in database |
| 500 Internal Server Error | Unexpected server error | Database connection issues |

All error responses follow this format:
```json
{
  "status": 400,
  "message": "Description of the error",
  "timestamp": "2026-04-23T10:30:00"
}
```

## Database Schema

### orders table
- `id` (BIGINT, Primary Key, Auto-generated)
- `customer_name` (VARCHAR, Non-null)
- `sender_address` (VARCHAR, Non-null)
- `delivery_address` (VARCHAR, Non-null)
- `current_status` (ENUM, Non-null)
- `created_at` (TIMESTAMP, Auto-generated)

### status_history table
- `id` (BIGINT, Primary Key, Auto-generated)
- `order_id` (BIGINT, Foreign Key, Non-null)
- `status` (ENUM, Non-null)
- `changed_at` (TIMESTAMP, Non-null)

## Project Structure

```
com.logistics.order/
├── SenditApplication.java          # Spring Boot Application
├── config/
│   └── OpenApiConfig.java           # Swagger/OpenAPI Configuration
├── controller/
│   └── OrderController.java         # REST API Endpoints
├── service/
│   └── OrderService.java            # Business Logic
├── repository/
│   ├── OrderRepository.java         # Order Data Access
│   └── StatusHistoryRepository.java # Status History Data Access
├── entity/
│   ├── Order.java                   # Order Entity
│   └── StatusHistory.java           # Status History Entity
├── enums/
│   └── OrderStatus.java             # Order Status Enum
├── dto/
│   ├── CreateOrderRequest.java      # Create Order DTO
│   ├── UpdateStatusRequest.java     # Update Status DTO
│   ├── OrderResponse.java           # Order Response DTO
│   ├── StatusHistoryResponse.java   # History Response DTO
│   └── ErrorResponse.java           # Error Response DTO
└── exception/
    ├── GlobalExceptionHandler.java        # Exception Handling
    ├── OrderNotFoundException.java        # Custom Exception
    └── InvalidStatusTransitionException.java # Custom Exception
```

## API Testing

### Using Swagger UI
1. Navigate to `http://localhost:8080/swagger-ui.html`
2. Click on each endpoint to expand details
3. Click "Try it out" to test

### Using cURL

**Create Order:**
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "John Doe",
    "senderAddress": "123 Sender Street, NY 10001",
    "deliveryAddress": "456 Receiver Avenue, LA 90001"
  }'
```

**Get All Orders:**
```bash
curl http://localhost:8080/api/orders
```

**Update Status:**
```bash
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "PICKED_UP"}'
```

**Get Status History:**
```bash
curl http://localhost:8080/api/orders/1/history
```

## Troubleshooting

### Database Connection Issues
- Ensure MySQL is running: `sudo service mysql status`
- Verify credentials in `application.properties`
- Create database if it doesn't exist

### Application Won't Start
- Check Java version: `java -version` (should be 21+)
- Clean and rebuild: `mvn clean install`
- Check for port conflicts: `lsof -i :8080`

### Swagger UI Not Accessible
- Verify application is running on `http://localhost:8080`
- Check network connectivity
- Clear browser cache

---

**Created:** April 2026  
**Version:** 1.0.0

