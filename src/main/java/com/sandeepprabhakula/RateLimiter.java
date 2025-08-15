package com.sandeepprabhakula;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RateLimiter {
    // The Default value for the rate Limiter is 10 Requests per second
    int value() default 10 ;
    String timeUnit() default "SECONDS";
}
