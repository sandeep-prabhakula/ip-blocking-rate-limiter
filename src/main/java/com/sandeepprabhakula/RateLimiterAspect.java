package com.sandeepprabhakula;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Aspect
@Component
public class RateLimiterAspect {
    // for storing the IP address and requests count.
    // TODO: Can be replaced with Redis Cache also
    private final ConcurrentHashMap<String, Integer> requestCounts = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> timestamps = new ConcurrentHashMap<>();

    @Around("@annotation(rateLimiter)")
    public Object rateLimit(ProceedingJoinPoint joinPoint, RateLimiter rateLimiter)throws Throwable{
        HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
        String ip = request.getRemoteAddr();
        int maxRequests = rateLimiter.value();
        String unit = rateLimiter.timeUnit();
        TimeUnit timeUnit = TimeUnit.valueOf(unit);
        long windowMillis = timeUnit.toMillis(1);
        String key = ip + ":" + joinPoint.getSignature().toShortString();

        long now = System.currentTimeMillis();
        long windowStart = now - windowMillis;

        // Reset count if a time window expired
        if (timestamps.getOrDefault(key, 0L) < windowStart) {
            requestCounts.put(key, 0);
            timestamps.put(key, now);
        }

        // Increment request count
        int currentCount = requestCounts.getOrDefault(key, 0) + 1;
        requestCounts.put(key, currentCount);

//        Throwing the exception when limits gets exceeded.
        if (currentCount > maxRequests) {
            throw new RateLimitExceededException("Rate limit exceeded for IP: " + ip +
                    ". Allowed: " + maxRequests + " requests per " + unit);
        }
        // Forwarding with the request if requests are not exceeded.
        return joinPoint.proceed();
    }
}
