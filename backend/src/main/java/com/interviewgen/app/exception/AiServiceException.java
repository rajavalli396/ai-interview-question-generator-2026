package com.interviewgen.app.exception;

/** Thrown when the Gemini API call fails or returns an unparsable response. */
public class AiServiceException extends RuntimeException {
    public AiServiceException(String message) {
        super(message);
    }

    public AiServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
