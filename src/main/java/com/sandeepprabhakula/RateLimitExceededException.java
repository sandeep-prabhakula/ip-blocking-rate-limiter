package com.sandeepprabhakula;

public class RateLimitExceededException extends RuntimeException{
    RateLimitExceededException(String message){
        super(message);
    }
}
