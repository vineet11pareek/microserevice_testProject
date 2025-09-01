# Development Process and Errors Encountered

This document tracks the development process, issues faced, their root causes, and the applied solutions for the Job, Company, and Review microservices project.

---

## 1. Kubernetes DNS Issues
**Problem:**  
- `kubectl get pods -n kube-system -l k8s-app=kube-dns` showed no resources found.  
- PostgreSQL service unreachable after some time due to DNS resolution failing.  

**Root Cause:**  
- CoreDNS pods were not running.  
- Sometimes DNS service was disabled or crashed.  

**Solution:**  
- Enabled/reinstalled CoreDNS using:  
  ```bash
  kubectl apply -f https://storage.googleapis.com/kubernetes-the-hard-way/coredns.yaml
  ```  
- Ensured `coredns` deployment is up with:  
  ```bash
  kubectl get pods -n kube-system -l k8s-app=kube-dns
  ```  
- Monitored logs to ensure stability.  
- If DNS goes down again, check resource limits, cluster events, and restart the `coredns` deployment.

---

## 2. Spring Boot Test Context Failure
**Problem:**  
- Error: `Failed to load ApplicationContext for ReviewmsApplicationTests`.  

**Root Cause:**  
- Missing bean `CompanyClient` in `ReviewServiceImpl`.  

**Solution:**  
- Added `@EnableFeignClients(basePackages = "com.working.reviewms.clients")` in the `ReviewmsApplication` class.  
- Ensured `CompanyClient` interface is annotated with `@FeignClient`.  

---

## 3. Docker Image Push Layers Mounted from Another Repo
**Problem:**  
- While pushing `reviewms` Docker image, some layers showed `Mounted from vineet00pareek/companyms`.  

**Root Cause:**  
- Docker detected identical layers already pushed in `companyms` image, so it reused them.  

**Solution:**  
- This is **expected behavior**. Docker optimizes pushes by reusing identical layers across repositories. No issue here.  

---

## 4. Intermittent PostgreSQL Connectivity Issues
**Problem:**  
- PostgreSQL became unreachable after ~1 hour of running.  

**Root Cause:**  
- DNS resolution failing again due to CoreDNS instability.  

**Solution:**  
- Same as Kubernetes DNS fix above.  
- Long-term solution: Ensure CoreDNS deployment has enough resources, consider restarting it as a DaemonSet, and configure liveness probes.  

---

## 5. Gateway Configuration Not Working
**Problem:**  
- Spring Cloud Gateway was not routing traffic.  

**Root Cause:**  
- Wrong/missing configuration in `application.properties`.  

**Solution:**  
- Corrected properties file:  
  ```properties
  spring.cloud.gateway.routes[0].id=company-microservices
  spring.cloud.gateway.routes[0].uri=http://localhost:8081
  spring.cloud.gateway.routes[0].predicates[0]=Path=/company/**
  ```

---

## 6. Resilience4j Error
**Problem:**  
- Error: `limitForPeriod has no properties`.  

**Root Cause:**  
- Invalid Resilience4j configuration in `application.yml`.  

**Solution:**  
- Corrected config example:  
  ```yaml
  resilience4j.ratelimiter:
    instances:
      companyService:
        limitForPeriod: 10
        limitRefreshPeriod: 1s
        timeoutDuration: 0
  ```

---

## Summary
- **DNS Issues (CoreDNS going down)** → Fixed by reinstalling and monitoring CoreDNS.  
- **Spring Boot Test Failures (Missing Bean)** → Fixed by enabling Feign Clients.  
- **Docker Push Mounted Layers** → Expected Docker optimization.  
- **Gateway Routing Not Working** → Fixed properties config.  
- **Resilience4j Error** → Fixed YAML config.  

This document should be kept in Git as a reference for future debugging.

---
