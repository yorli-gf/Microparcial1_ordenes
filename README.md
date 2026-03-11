# Ordenes Service

Microservicio dedicado al procesamiento y gestión de las órdenes de compra.

## 🚀 Tecnologías
- **Java 21**
- **Spring Boot 3.3.5**
- **Spring Data MongoDB** (Persistencia)
- **AWS SDK / LocalStack** (Logging en CloudWatch)
- **Eureka Client**
- **Lombok**

## ⚙️ Configuración Principal
- **Puerto:** `8082`
- **Base de Datos:** MongoDB (`ordenes`)
- **Logs:** Integración con CloudWatch en el grupo `ordenes-log-group`.

## 🛠️ Ejecución
```bash
./mvnw spring-boot:run
```
