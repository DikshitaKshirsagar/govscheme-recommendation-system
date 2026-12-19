package com.govscheme.recommendation.service;

/** Thrown when the AI service cannot be reached or does not give a usable answer. */
public class AiServiceException extends RuntimeException {

    public AiServiceException(String message, Throwable cause) {
        super(message, cause);
    }

    public AiServiceException(String message) {
        super(message);
    }
}