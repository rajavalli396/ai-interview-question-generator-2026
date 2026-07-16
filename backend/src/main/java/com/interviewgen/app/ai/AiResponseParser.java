package com.interviewgen.app.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interviewgen.app.dto.QuestionAnswerDto;
import com.interviewgen.app.exception.AiServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Parses the raw JSON text produced by Gemini into {@link QuestionAnswerDto}
 * and tips lists. Defensive against minor formatting quirks (e.g. stray
 * markdown fences) that language models occasionally still emit.
 */
@Component
@Slf4j
public class AiResponseParser {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public ParsedAiResult parse(String rawText) {
        String cleaned = stripMarkdownFences(rawText);

        try {
            JsonNode root = objectMapper.readTree(cleaned);

            List<QuestionAnswerDto> qaList = new ArrayList<>();
            for (JsonNode qNode : root.path("questions")) {
                qaList.add(new QuestionAnswerDto(
                        qNode.path("question").asText(),
                        qNode.path("answer").asText()
                ));
            }

            List<String> tips = new ArrayList<>();
            for (JsonNode tipNode : root.path("tips")) {
                tips.add(tipNode.asText());
            }

            if (qaList.isEmpty()) {
                throw new AiServiceException("AI service returned no questions.");
            }

            return new ParsedAiResult(qaList, tips);

        } catch (AiServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to parse AI JSON content: {}", cleaned, e);
            throw new AiServiceException("AI service returned an unexpected format.", e);
        }
    }

    private String stripMarkdownFences(String text) {
        if (text == null) return "";
        return text.replaceAll("(?s)```json", "")
                .replaceAll("(?s)```", "")
                .trim();
    }

    public record ParsedAiResult(List<QuestionAnswerDto> qaList, List<String> tips) {
    }
}
