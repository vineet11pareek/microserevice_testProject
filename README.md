# microserevice_testProject
=======
# 🚀 Spring Boot to Microservices Journey – From Monolith to Kubernetes

## 📌 Introduction

This project is a complete learning and development journey where we start with Spring Boot basics (monolithic architecture) and gradually move toward modern cloud-native microservices deployed on Kubernetes.

The journey covers:

- Building REST APIs with Spring Boot  
- Adding persistence with JPA and PostgreSQL  
- Migrating to microservices architecture  
- Implementing service discovery, API Gateway, distributed tracing  
- Ensuring fault tolerance with Resilience4J  
- Using RabbitMQ for async communication  
- Packaging and containerization with Docker  
- Deployment with Kubernetes  

---

## 🏗 Development Stages

### 1️⃣ Monolithic Application – Spring Boot Basics
- Introduction to APIs, status codes, and HTTP methods  
- Building REST APIs with Spring Boot  
- Using `application.properties` for configuration  
- CRUD operations for Jobs, Companies, and Reviews  
- In-memory DB with H2  
- Postman setup for testing  

### 2️⃣ Persistence Layer – JPA Integration
- Introduction to JPA & Hibernate  
- Entity-Repository-Service structure  
- Persisting data in H2 Database  
- Relationship management (Company ↔ Reviews)  

### 3️⃣ Spring Boot Actuator
- Enabled health, info, metrics, and loggers endpoints  
- Exposed `/actuator` endpoints for monitoring  

### 4️⃣ Docker with Spring Boot
- Introduction to Docker concepts  
- Containerized the Spring Boot application  
- Built Docker images and tested locally  

### 5️⃣ Migration to PostgreSQL
- Setup PostgreSQL with Docker  
- Used pgAdmin for DB management  
- Connected Spring Boot with PostgreSQL  
- Configured Docker Compose for multi-container setup  

### 6️⃣ Moving to Microservices
- Broke monolith into microservices:
  - Job Service  
  - Company Service  
  - Review Service  
- Each service with its own DB (PostgreSQL)  
- Containerized microservices with Docker Compose  

### 7️⃣ Inter-Service Communication
- Introduced `RestTemplate` for synchronous communication  
- Implemented DTO pattern  
- Later enhanced with OpenFeign Clients  

### 8️⃣ Service Discovery with Eureka
- Setup Eureka Service Registry  
- Registered all microservices  
- Enabled load-balanced communication  

### 9️⃣ Distributed Tracing
- Setup Zipkin with Spring Boot Micrometer  
- Enabled tracing across microservices  

### 🔟 Centralized Configuration
- Setup Spring Cloud Config Server  
- Externalized configurations in Git repository  
- Connected microservices as Config Clients  

### 1️⃣1️⃣ API Gateway
- Introduced Spring Cloud Gateway  
- Centralized routing via service names from Eureka  
- Secured and simplified external API access  

### 1️⃣2️⃣ Fault Tolerance & Resilience
- Integrated Resilience4J for:
  - Circuit Breaker  
  - Retry  
  - Rate Limiting  
  - Fallback mechanisms  

### 1️⃣3️⃣ Asynchronous Communication with RabbitMQ
- Setup RabbitMQ with Docker  
- Published & consumed messages across microservices  
- Used queues to update Company Ratings  

### 1️⃣4️⃣ Packaging & Deployment
- Packaged each microservice into JAR  
- Dockerized all services  
- Setup Docker Compose for running full system  

### 1️⃣5️⃣ Kubernetes Deployment
- Setup Minikube for local K8s cluster  
- Deployed microservices as Pods  
- Used ReplicaSets & Deployments for scaling  
- Exposed services using K8s Service objects  
- API Gateway & Config Server deployed in K8s  

---

## ⚙️ Deployment Steps
# Development Process and Errors Encountered

This document contains the development journey, encountered issues, root causes, and their solutions for the microservices-based application consisting of Job, Company, and Review microservices.

---

## 1. Local Development (Docker Compose)

### Steps:
1. Run the containers:
   ```bash
   docker-compose up -d
   ```

2. Verify services:
   - **Postgres** → `localhost:5432`
   - **PgAdmin** → `http://localhost:5050`
   - **Service Registry (Eureka)** → `http://localhost:8761`
   - **Zipkin** → `http://localhost:9411`
   - **RabbitMQ Management** → `http://localhost:15672`
   - **Microservices** →
     - Company: `http://localhost:8081`
     - Job: `http://localhost:8082`
     - Review: `http://localhost:8083`
     - Gateway: `http://localhost:8084`
   - **Config Server** → `http://localhost:8080`

3. Troubleshooting common errors:
   - **Postgres connection refused** → Ensure `PGDATA` folder permissions are correct.
   - **Microservice not registering in Eureka** → Check `EUREKA_CLIENT_SERVICEURL_DEFAULTZONE`.
   - **Config Server not found** → Verify `SPRING_PROFILES_ACTIVE=docker`.

---

## 2. Kubernetes Deployment

Folder structure (excluding the unused `first` folder):

```
bootstrap/
  company/
  job/
  review/
services/
  postgres/
  rabbitmq/
  zipkin/
```

### Steps:

#### a) Deploy Databases & Middleware
- **Postgres**
   ```bash
   kubectl apply -f services/postgres/configmap.yaml
   kubectl apply -f services/postgres/volume.yaml
   kubectl apply -f services/postgres/statefulset.yaml
   kubectl apply -f services/postgres/service.yaml
   ```

- **RabbitMQ**
   ```bash
   kubectl apply -f services/rabbitmq/rabbitmq-deployment.yaml
   kubectl apply -f services/rabbitmq/rabbitmq-service.yaml
   ```

- **Zipkin**
   ```bash
   kubectl apply -f services/zipkin/zipkin-deployment.yaml
   kubectl apply -f services/zipkin/zipkin-service.yaml
   ```

#### b) Deploy Microservices
- **Company Service**
   ```bash
   kubectl apply -f bootstrap/company/company-deployment.yaml
   kubectl apply -f bootstrap/company/company-service.yaml
   ```

- **Job Service**
   ```bash
   kubectl apply -f bootstrap/job/job-deployment.yaml
   kubectl apply -f bootstrap/job/job-service.yaml
   ```

- **Review Service**
   ```bash
   kubectl apply -f bootstrap/review/review-deployment.yaml
   kubectl apply -f bootstrap/review/review-service.yaml
   ```

### Validation
```bash
kubectl get pods
kubectl get svc
```

---

## 3. Common Errors & Fixes

- **CrashLoopBackOff** → Wrong env variables (ConfigMaps/Secrets mismatch with Docker Compose).
- **Service not reachable** → Check `targetPort` vs container `EXPOSE` port.
- **Postgres volume error** → Ensure PersistentVolumeClaim (PVC) is bound.
- **Eureka not showing services** → Wrong `EUREKA_CLIENT_SERVICEURL_DEFAULTZONE` in Deployment YAML.
- **CoreDNS issue** → CoreDNS pods crash or auto-terminate, breaking service discovery. Fixed by:
  - Checking logs: `kubectl logs -n kube-system -l k8s-app=kube-dns`
  - Restarting DNS: `kubectl rollout restart deployment coredns -n kube-system`
  - Ensuring cluster resources (CPU/memory) are sufficient.

---

## 4. Lessons Learned

1. Start with **Docker Compose** for debugging and validating services locally.
2. Gradually migrate to **Kubernetes** with one service at a time.
3. Keep **ConfigMaps/Secrets** consistent across environments.
4. Always validate **ports and environment variables** in manifests.
5. Monitor **CoreDNS** to ensure reliable service discovery.
6. Document each error and fix for faster resolution in the future.

---
