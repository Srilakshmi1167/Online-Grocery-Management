🛒 FreshCart – Online Grocery Management System

📌 Project Overview

FreshCart is a microservices-based Online Grocery Management System developed using Java and Spring Boot. The application manages users, products, shopping carts, orders, inventory, and delivery operations through independently deployed microservices.

The system uses API Gateway for centralized routing, Eureka Server for service discovery, and JWT (JSON Web Token) for secure authentication and authorization. Multiple service instances are deployed to demonstrate load balancing and scalability.

✨ Key Features

- **User Management** – User registration, login and user-related operations.
- **Product Management** – Manage and retrieve grocery products.
- **Cart Management** – Add, retrieve and manage shopping cart items.
- **Order Management** – Create, retrieve, update and delete orders.
- **Inventory Management** – Manage stock and product inventory.
- **Delivery Management** – Manage delivery-related operations.
- **JWT Authentication** – Secure API endpoints using JWT authentication.
- **API Gateway** – Centralized routing to all backend microservices.
- **Service Discovery** – Eureka Server for microservice registration and discovery.
- **Load Balancing** – Multiple instances of Order and User services.
- **REST APIs** – Communication between services using REST-based endpoints.

<img width="1536" height="1024" alt="soa" src="https://github.com/user-attachments/assets/cc578382-1e2d-4fa4-b17b-b5510eccc145" />

🏗️ System Architecture

```mermaid
flowchart TD
    A[Client / Postman] --> B[API Gateway - 8000]
    B --> C[Eureka Server - 8761]
    B --> D[User Service]
    B --> E[Product Service - 8095]
    B --> F[Cart Service - 8098]
    B --> G[Order Service]
    B --> H[Inventory Service - 8099]
    B --> I[Delivery Service - 8097]
    B --> J[TaskHub - 8100]
    D --> D1[User Instance]
    D --> D2[User Instance]
    D --> D3[User Instance]
    G --> G1[Order Instance - 8101]
    G --> G2[Order Instance - 8103]
```

 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Spring Boot | Microservice development |
| Spring Cloud Gateway | API routing |
| Netflix Eureka | Service discovery |
| Spring Security | Security |
| JWT | Authentication |
| REST API | Service communication |
| Maven | Build and dependency management |
| Postman | API testing |
| Git & GitHub | Version control |

📡 Microservices and Ports

| Service | Port |
|---|---:|
| API Gateway | 8000 |
| Eureka Server | 8761 |
| User Service | 8090, 8093, 8102 |
| Product Service | 8095 |
| Cart Service | 8098 |
| Delivery Service | 8097 |
| Inventory Service | 8099 |
| Order Service | 8101, 8103 |
| TaskHub | 8100 |

🔐 Authentication and Security

FreshCart implements JWT-based authentication to secure API endpoints.

- User login through the API Gateway.
- JWT token generation upon successful authentication.
- Token validation at the API Gateway.
- Protected endpoints require a valid Bearer token.
- Requests without a valid token are rejected with `401 Unauthorized`.

Login Endpoint

```http
POST http://localhost:8000/users/login?email=YOUR_EMAIL&password=YOUR_PASSWORD
```
 Authorization

Include the JWT token in the Authorization header:

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

🔗 API Gateway Routes

| Route | Target Service |
|---|---|
| `/users/**` | User Service |
| `/products/**` | Product Service |
| `/cart/**` | Cart Service |
| `/orders/**` | Order Service |
| `/deliveries/**` | Delivery Service |
| `/api/**` | Inventory Service |

All API requests are accessed through the API Gateway.

🧪 Testing

API functionality is tested using Postman.

 CRUD Operations

- Create orders using POST requests.
- Retrieve orders using GET requests.
- Update orders using PUT requests.
- Delete orders using DELETE requests.

### Load Balancing

Multiple instances of Order Service and User Service are registered with Eureka.

Order service instance endpoint:

```http
GET http://localhost:8000/orders/instance
```

Repeated requests demonstrate responses from different Order Service instances.

JWT Authentication Testing

| Test Scenario | Expected Result |
|---|---|
| Request without token | 401 Unauthorized |
| Request with invalid token | 401 Unauthorized |
| Request with valid token | 200 OK |
| Successful login | JWT token generated |

 Run Maven Tests

```bash
mvn test
```

🚀 Running the Project

1. Start Eureka Server.
2. Start the backend microservices.
3. Start multiple instances of Order Service and User Service.
4. Start API Gateway.
5. Verify service registration through Eureka Dashboard.
6. Use Postman to test the API endpoints.

 Eureka Dashboard

```text
http://localhost:8761/
```

API Gateway

```text
http://localhost:8000/
```

 📈 Project Goals

- Build a scalable microservices architecture.
- Implement secure API access using JWT.
- Demonstrate service discovery and load balancing.
- Perform REST API CRUD operations.
- Test API functionality and authentication.
- Develop a distributed backend system using Spring Boot.

 🔮 Future Enhancements

- Automated unit, integration and contract testing.
- Docker-based deployment.
- Payment gateway integration.
- Real-time order tracking.
- Notification service.
- Cloud deployment.

👩‍💻 Project

**FreshCart – Online Grocery Management System**

Developed as a microservices-based backend project using Java, Spring Boot, Spring Cloud, REST APIs and JWT authentication.
