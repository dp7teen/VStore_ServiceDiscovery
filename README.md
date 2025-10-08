# ☁️ VStore - Eureka Discovery Server

This is the **Eureka Discovery Server** for the VStore microservices-based e-commerce platform. Its sole responsibility is to act as a **service registry**, allowing all other microservices to find and communicate with each other.

This service is a central component of the [VStore project](https://github.com/your-username/VStore) and must be running for other services to function correctly.

---

## ⚙️ Core Technology

* **Framework**: Spring Boot
* **Service Discovery**: Spring Cloud Netflix Eureka Server

---

## 🔑 Configuration

The server's port is configured via the `PORT` environment variable or in `application.properties`.

* **`PORT`**: `8761` (Default)

---

## ▶️ How to Run

1.  Navigate to the `VStore-EurekaServer/` directory.
2.  Run the service using Maven:
    ```bash
    mvn spring-boot:run
    ```
3.  You can access the Eureka Dashboard to see all registered services at:
    **[http://localhost:8761](http://localhost:8761)**
