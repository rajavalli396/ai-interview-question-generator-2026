package com.interviewgen.app.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interviewgen.app.exception.AiServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class GeminiClient {

    private final WebClient webClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${openrouter.api.key}")
    private String apiKey;

    @Value("${openrouter.api.url}")
    private String apiUrl;

    @Value("${gemini.api.timeout.seconds:30}")
    private long timeoutSeconds;

    public GeminiClient(WebClient geminiWebClient) {
        this.webClient = geminiWebClient;
    }

    public String generateContent(String prompt) {

        System.out.println("========== OPENROUTER METHOD CALLED ==========");

        Map<String, Object> requestBody = Map.of(
                "model", "cohere/north-mini-code:free",
                "messages", List.of(
                        Map.of(
                                "role", "user",
                                "content", prompt
                        )
                ),
                "temperature", 0.7
        );

        try {

            System.out.println("API URL : " + apiUrl);

            String rawResponse = webClient.post()
                    .uri(apiUrl)
                    .header("Authorization", "Bearer " + apiKey)
                    .header("HTTP-Referer", "http://localhost")
                    .header("X-Title", "AI Interview Generator")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .timeout(Duration.ofSeconds(timeoutSeconds))
                    .block();

            System.out.println("========== RAW RESPONSE ==========");
            System.out.println(rawResponse);
            System.out.println("==================================");

            return extractTextFromResponse(rawResponse);

        } catch (Exception e) {

            System.out.println("========== OPENROUTER ERROR ==========");
            e.printStackTrace();
            System.out.println("======================================");

            throw new AiServiceException("Failed to call OpenRouter API.", e);
        }
    }

    private String extractTextFromResponse(String rawResponse) {

        try {

            JsonNode root = objectMapper.readTree(rawResponse);

            String content = root.path("choices")
                    .path(0)
                    .path("message")
                    .path("content")
                    .asText();

            System.out.println("========== AI CONTENT ==========");
            System.out.println(content);
            System.out.println("================================");

            return content;

        } catch (Exception e) {

            System.out.println("========== PARSE ERROR ==========");
            System.out.println(rawResponse);
            e.printStackTrace();
            System.out.println("=================================");

            throw new AiServiceException("Unable to parse OpenRouter response.", e);
        }
        
    }
}