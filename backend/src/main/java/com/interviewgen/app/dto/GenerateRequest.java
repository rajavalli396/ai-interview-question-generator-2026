package com.interviewgen.app.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GenerateRequest {

    @NotBlank(message = "Technology is required")
    private String technology;

    @NotBlank(message = "Difficulty is required")
    private String difficulty;

    @NotBlank(message = "Experience is required")
    private String experience;

    /** Number of questions to generate. Defaults to 10 if not provided. */
    private Integer count = 10;
}
