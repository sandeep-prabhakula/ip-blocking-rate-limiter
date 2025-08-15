# IP Rate Limiter - Maven Artifact

A lightweight **Spring Boot** library to enforce **IP-based rate limiting** on REST endpoints using custom annotations. Easily integrate with any Spring project to prevent abuse or excessive API calls.

## 📦 Features
- **Custom Annotation**: Apply rate limits with `@RateLimitByIP`.
- **Flexible Configuration**: Define limits per second/minute/hour.
- **Fallback Handling**: Graceful responses when limits are exceeded.
- **Thread-Safe**: Uses `ConcurrentHashMap` for single-instance apps.
- **AOP-Powered**: Non-intrusive integration with Spring AOP.

## 🚀 Installation

### 1. Add the Dependency
Include the artifact in your `pom.xml`:

```xml  
<dependency>  
    <groupId>io.github.sandeep-prabhakula</groupId>  
    <artifactId>ipRateLimiter</artifactId>  
    <version>1.0.0</version>  
</dependency>  
```
## 🛠 Usage
### 1. Annotate your endpoints
Apply `@RateLimiter` to any Spring-managed method.
```java
@RestController  
public class PaymentController {  
    @RateLimitByIP // 10 requests/sec per IP  
    @GetMapping("/pay")  
    public String processPayment() {  
        return "Payment processed!";  
    }  
}  
```

### 2. Custom request limit and time unit
Apply custom request limit and time unit in the `@RateLimiter` annotation.
```java
@RestController  
public class PaymentController {  
    // Time unit accepted types SECONDS/MINUTES/HOURS
    @RateLimitByIP(value = 5, timeUnit = "SECONDS") // 5 requests/sec per IP
    @GetMapping("/pay")  
    public String processPayment() {  
        return "Payment processed!";  
    }  
} 
```

## 🧪 Example Output
### Success (within limit)
```http
GET /pay  
Response: 200 OK  
Body: "Payment processed!"  
```
### Failure (Rate limit exceeded)
```http
GET /pay  
Response: 200 OK  
Body: "Payment processed!"  
```

### 📜 License
MIT License.
