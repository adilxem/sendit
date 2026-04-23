# Quick Start Guide - SendIt Order Management System

## 5-Minute Quick Start

### Prerequisites Check
- [ ] Java 21+ installed: `java -version`
- [ ] MySQL running: `sudo service mysql status`
- [ ] Maven installed: `mvn -version`

## Setup

1. Copy the example properties file:
   ```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties

### Step 1: Create Database (2 minutes)

```bash
# Option A: Using MySQL CLI
mysql -u root -p < database-setup.sql

# Option B: Using MySQL Workbench
# Open database-setup.sql file and execute
```

You'll be prompted for your MySQL root password.

### Step 2: Update Database Credentials (1 minute)

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/logistics_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD_HERE
```

### Step 3: Start the Application (2 minutes)

```bash
cd /path/to/sendit
mvn spring-boot:run
```

You should see:
```
Started SenditApplication in X.XXX seconds
```

### Step 4: Test the API

**Option 1: Swagger UI (Recommended)**
- Open browser → http://localhost:8080/swagger-ui.html
- Click "Try it out" on any endpoint

**Option 2: Run cURL commands**

```bash
# Create an order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"customerName":"Test Customer","senderAddress":"123 Main St","deliveryAddress":"456 Oak Ave"}'

# Get all orders
curl http://localhost:8080/api/orders

# Update status (replace 1 with actual order ID)
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{"status":"PICKED_UP"}'

# Get order history
curl http://localhost:8080/api/orders/1/history
```

## Endpoints Reference

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders` | Create new order |
| GET | `/api/orders` | List all orders |
| GET | `/api/orders/{id}` | Get order details |
| PUT | `/api/orders/{id}/status` | Update order status |
| GET | `/api/orders/{id}/history` | Get status history |

## Status Transitions

Valid status changes:
- `CREATED` → `PICKED_UP` or `CANCELLED`
- `PICKED_UP` → `IN_TRANSIT` or `CANCELLED`
- `IN_TRANSIT` → `OUT_FOR_DELIVERY` or `CANCELLED`
- `OUT_FOR_DELIVERY` → `DELIVERED` or `CANCELLED`
- `DELIVERED` → (No changes allowed - terminal state)
- `CANCELLED` → (No changes allowed - terminal state)

## Troubleshooting

**Error: Database connection failed**
```
Solution: Verify MySQL is running and credentials are correct
- Check: mysql -u root -p -e "SELECT 1"
- Update: src/main/resources/application.properties
```

**Error: Port 8080 already in use**
```
Find process: lsof -i :8080
Kill process: kill -9 {PID}
Or change port in application.properties: server.port=8081
```

**Error: Class not found or compilation errors**
```
Rebuild: mvn clean install
```

## Full Documentation

See `README.md` for comprehensive documentation including:
- Complete API reference
- Database schema details
- Project structure
- Advanced configuration
- Future enhancements

---

**Need help?** Check the logs in console output or refer to README.md

