# Eureka Server - Service Discovery

Netflix Eureka Server for microservices service discovery and registration.

## 🎯 Purpose

**Clean Architecture Principle:** Infrastructure Layer
- Service Registration: Microservices register themselves
- Service Discovery: Services find each other
- Health Monitoring: Automatic health checks
- Load Balancing Support: Client-side load balancing

## 🚀 Tech Stack

- **Spring Boot**: 3.2.2
- **Spring Cloud**: 2023.0.0
- **Java**: 17
- **Netflix Eureka**: Service Discovery

## 📋 Running

### Local Development

```bash
# Build
./mvnw clean package

# Run
./mvnw spring-boot:run

# Or with specific profile
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev