package com.interviewgen.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the AI Interview Question Generator backend.
 *
 * This Spring Boot application exposes REST APIs for:
 *  - User authentication (register / login) secured with JWT
 *  - AI-powered interview question generation via Google Gemini API
 *  - Interview history management (save / view / delete)
 */
@SpringBootApplication
public class InterviewGeneratorApplication {

    public static void main(String[] args) {
        SpringApplication.run(InterviewGeneratorApplication.class, args);
    }
}
