# E-Commerce Order Management System

A robust Spring Boot application for managing e-commerce orders with state-based order processing, scheduled jobs, and comprehensive REST APIs.

## 📋 Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Database](#database)
- [Testing](#testing)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Author](#author)

---

## ✨ Features

- **Order Management**: Create, retrieve, filter, and cancel orders
- **State Pattern Implementation**: Order status transitions (PENDING → PROCESSING → SHIPPED → DELIVERED)
- **Payment Validation**: Support for ADVANCE and COD payment types with validation
- **Scheduled Jobs**: Automatic order status updates using Quartz Scheduler (every 5 minutes)
- **Advanced Filtering**: Filter orders by customer, status, payment type, delivery speed, and date range
- **Exception Handling**: Global exception handler with detailed error responses
- **AOP Logging**: Method entry/exit logging for controllers and services
- **Test Data**: Pre-populated database with 15 sample orders
- **Comprehensive Testing**: Unit tests with high code coverage

---

## 🛠 Technologies Used

- **Java 17+**
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **Hibernate**
- **H2 Database** (In-Memory)
- **Quartz Scheduler**
- **Lombok**
- **JUnit 5**
- **Mockito**
- **AssertJ**
- **Maven**

---

## 📦 Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK) 17 or higher**
  - Check version: `java -version`
  - Download from: [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)

- **Maven 3.6+**
  - Check version: `mvn -version`
  - Download from: [Apache Maven](https://maven.apache.org/download.cgi)

- **Git** (Optional, for cloning)
  - Check version: `git --version`

---

## 🚀 Getting Started

### 1. Clone or Download the Repository

```bash
# Using Git
git clone <repository-url>
cd demo

# Or download and extract the ZIP file
```

### 2. Build the Project

```bash
# Clean and compile the project
mvn clean install

# Or just compile without running tests
mvn clean install -DskipTests
```

---

## ▶️ Running the Application

### Option 1: Using Maven

```bash
mvn spring-boot:run
```

### Option 2: Using Java (after building)

```bash
# First, build the JAR file
mvn clean package

# Then run it
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

### Option 3: Using IDE

1. Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code)
2. Navigate to `src/main/java/com/ecommerce/demo/DemoApplication.java`
3. Run the `main` method

---

## 📡 API Endpoints

Once the application is running, it will be available at: **http://localhost:8080**

### Order Management APIs

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `POST` | `/api/orders` | Create a new order | OrderDTO (JSON) |
| `GET` | `/api/orders/{id}` | Get order by ID | - |
| `GET` | `/api/orders` | Get filtered orders | Query Parameters |
| `PUT` | `/api/orders/{id}/cancel` | Cancel an order | - |

### Example API Calls

#### 1. Create Order

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1001,
    "totalAmount": 250.00,
    "taxAmount": 20.00,
    "couponDiscount": 10.00,
    "paymentType": "ADVANCE",
    "paymentStatus": "PAID",
    "deliverySpeed": "EXPRESS",
    "deliveryFee": 15.00,
    "orderItems": [
      {
        "productId": 101,
        "quantity": 2,
        "price": 100.00,
        "subtotal": 200.00
      }
    ]
  }'
```

#### 2. Get Order by ID

```bash
curl http://localhost:8080/api/orders/1
```

#### 3. Get Filtered Orders

```bash
# Filter by customer ID
curl "http://localhost:8080/api/orders?customerId=1001"

# Filter by order status
curl "http://localhost:8080/api/orders?orderStatus=PENDING"

# Filter by multiple criteria
curl "http://localhost:8080/api/orders?customerId=1001&orderStatus=PENDING&paymentType=ADVANCE&page=0&size=10"

# Filter by date range
curl "http://localhost:8080/api/orders?orderDateFrom=2025-10-01T00:00:00&orderDateTo=2025-10-31T23:59:59"
```

#### 4. Cancel Order

```bash
curl -X PUT http://localhost:8080/api/orders/1/cancel
```

### Response Formats

**Success Response (200 OK):**
```json
{
  "id": 1,
  "customerId": 1001,
  "orderDate": "2025-10-24T12:00:00",
  "orderStatus": "PENDING",
  "totalAmount": 250.00,
  "paymentType": "ADVANCE",
  "paymentStatus": "PAID",
  "deliverySpeed": "EXPRESS",
  "orderItems": [...]
}
```

**Error Response (400 Bad Request):**
```json
{
  "timestamp": "2025-10-24T12:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid payment combination: PaymentType=ADVANCE, PaymentStatus=FAILED",
  "path": "/api/orders"
}
```

---

## 💾 Database

### H2 Console

The application uses an **H2 in-memory database**. You can access the H2 console to view and query the database:

1. Navigate to: **http://localhost:8080/h2-console**
2. Use the following connection details:
   - **JDBC URL**: `jdbc:h2:mem:testdb`
   - **Username**: `sa`
   - **Password**: *(leave empty)*
3. Click "Connect"

### Pre-populated Test Data

The application automatically creates **15 sample orders** on startup with various:
- Order statuses (PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED)
- Payment types (ADVANCE, COD)
- Delivery speeds (REGULAR, EXPRESS, ONE_DAY)
- Multiple customers and order items

You can find the SQL scripts in:
- `src/main/resources/schema.sql` - Table definitions
- `src/main/resources/data.sql` - Test data

---

## 🧪 Testing

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=OrderServiceTest
```

### Run Tests with Coverage Report

```bash
mvn clean test jacoco:report
```

### Test Coverage

The project includes comprehensive unit tests for:
- ✅ Controllers (`OrderControllerTest`)
- ✅ Services (`OrderServiceTest`)
- ✅ Repositories (`OrderRepositoryTest`)
- ✅ State Pattern (`PendingStateImplTest`)
- ✅ Specifications (`OrderSpecificationTest`)
- ✅ Exception Handlers (`GlobalExceptionHandlerTest`)
- ✅ Scheduled Jobs (`OrderStatusUpdateJobTest`)

---

## 📁 Project Structure

```
demo/
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/demo/
│   │   │   ├── aspect/              # AOP logging
│   │   │   ├── config/              # Quartz and app configuration
│   │   │   ├── controller/          # REST controllers
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── entity/              # JPA entities
│   │   │   ├── exception/           # Custom exceptions & handlers
│   │   │   ├── job/                 # Quartz scheduled jobs
│   │   │   ├── repository/          # JPA repositories
│   │   │   ├── service/             # Business logic
│   │   │   ├── specification/       # JPA specifications (filtering)
│   │   │   └── state/               # State pattern implementation
│   │   │       ├── implementation/  # Order state implementations
│   │   │       └── transition/      # State transition logic
│   │   │           └── validation/  # Transition validations
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── schema.sql           # Database schema
│   │       └── data.sql             # Test data
│   └── test/
│       ├── java/com/ecommerce/demo/ # Unit tests
│       └── resources/
│           └── application.properties # Test configuration
├── pom.xml                          # Maven dependencies
└── README.md                        # This file
```

---

## ⚙️ Configuration

### Application Properties

Key configuration settings in `src/main/resources/application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:h2:mem:testdb
spring.h2.console.enabled=true

# JPA
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=false

# SQL Initialization
spring.sql.init.mode=always
spring.jpa.defer-datasource-initialization=true

# Error Handling
server.error.include-message=always
server.error.include-binding-errors=always

# Quartz Scheduler
spring.quartz.job-store-type=memory
spring.quartz.properties.org.quartz.threadPool.threadCount=5
```

### Scheduled Jobs

The application runs a **Quartz job every 5 minutes** that:
- Finds all orders in `PENDING` status
- Transitions them to `PROCESSING` status
- Logs the results

You can modify the schedule in `QuartzConfig.java`.

---

## 🔧 Troubleshooting

### Port Already in Use

If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### Maven Not Found

Ensure Maven is installed and added to your PATH:
```bash
export PATH=/path/to/maven/bin:$PATH  # Linux/Mac
set PATH=C:\path\to\maven\bin;%PATH%  # Windows
```

### Java Version Issues

Ensure you're using Java 17 or higher:
```bash
java -version
```

If needed, set `JAVA_HOME`:
```bash
export JAVA_HOME=/path/to/jdk-17      # Linux/Mac
set JAVA_HOME=C:\path\to\jdk-17       # Windows
```

---

## 📝 Business Rules

### Payment Validation
- **ADVANCE payment** requires `PAID` status
- **COD payment** accepts any payment status

### Order State Transitions
- `PENDING` → `PROCESSING` (via scheduled job or manual)
- `PENDING` → `CANCELLED` (manual cancellation only)
- `PROCESSING` → `SHIPPED`
- `SHIPPED` → `DELIVERED`

Invalid transitions will throw `InvalidOrderStateTransitionException`.

---

## 👤 Author

**Rahul Savsani**

---

## 📄 License

This project is for educational and demonstration purposes.

---

## 🎯 Next Steps

After running the application, you can:

1. **Access the H2 Console** to view the database
2. **Test the APIs** using the provided cURL commands or Postman
3. **Monitor the logs** to see the AOP logging in action
4. **Wait 5 minutes** to see the scheduled job automatically update order statuses

---

## 📞 Support

For questions or issues, please contact the development team.

---

**Happy Coding! 🚀**

