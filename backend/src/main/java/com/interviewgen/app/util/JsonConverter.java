package com.interviewgen.app.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interviewgen.app.dto.QuestionAnswerDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

/**
 * Converts between Java objects and JSON strings so that variable-length
 * question/answer/tip lists can be stored in single LONGTEXT columns.
 */
@Component
@Slf4j
public class JsonConverter {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String toJson(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            log.error("Failed to serialize object to JSON", e);
            return "[]";
        }
    }

    public List<QuestionAnswerDto> toQuestionAnswerList(String json) {
        if (json == null || json.isBlank()) return Collections.emptyList();
        try {
            return objectMapper.readValue(json, new TypeReference<List<QuestionAnswerDto>>() {});
        } catch (Exception e) {
            log.error("Failed to deserialize question/answer JSON", e);
            return Collections.emptyList();
        }
    }

    public List<String> toStringList(String json) {
        if (json == null || json.isBlank()) return Collections.emptyList();
        try {
            return objectMapper.readValue(json, new TypeReference<List<String>>() {});
        } catch (Exception e) {
            log.error("Failed to deserialize string list JSON", e);
            return Collections.emptyList();
        }
    }
}
