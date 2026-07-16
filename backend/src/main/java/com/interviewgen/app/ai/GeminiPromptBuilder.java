package com.interviewgen.app.ai;

import com.interviewgen.app.dto.GenerateRequest;
import org.springframework.stereotype.Component;

/**
 * Builds a precise, JSON-only prompt for the Gemini API based on the user's
 * chosen technology, difficulty, and experience level. Prompt engineering here
 * is deliberately strict to make the model's response reliably parseable.
 */
@Component
public class GeminiPromptBuilder {

    public String buildPrompt(GenerateRequest request) {
        int count = request.getCount() != null ? request.getCount() : 10;

        return """
                You are an expert technical interviewer. Generate exactly %d interview questions
                with detailed answers and 3 to 5 practical interview tips.

                Technology: %s
                Difficulty: %s
                Candidate Experience: %s

                Rules:
                - Questions must be relevant to the given technology and difficulty level.
                - Each answer must be clear, technically accurate, and 2-5 sentences long.
                - Tips must be practical advice for succeeding in an interview on this topic.
                - Return ONLY valid JSON. Do not include markdown fences, headings, or any extra text.

                Respond strictly in this JSON shape:
                {
                  "questions": [
                    { "question": "string", "answer": "string" }
                  ],
                  "tips": ["string", "string"]
                }
                """.formatted(count, request.getTechnology(), request.getDifficulty(), request.getExperience());
    }
}
