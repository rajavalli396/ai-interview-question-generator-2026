package com.interviewgen.app.service;

import com.interviewgen.app.ai.AiResponseParser;
import com.interviewgen.app.ai.GeminiClient;
import com.interviewgen.app.ai.GeminiPromptBuilder;
import com.interviewgen.app.dto.GenerateRequest;
import com.interviewgen.app.dto.GenerateResponse;
import com.interviewgen.app.entity.InterviewHistory;
import com.interviewgen.app.entity.User;
import com.interviewgen.app.exception.ResourceNotFoundException;
import com.interviewgen.app.repository.InterviewHistoryRepository;
import com.interviewgen.app.repository.UserRepository;
import com.interviewgen.app.util.JsonConverter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;

/**
 * Core business logic for generating interview questions via Gemini AI and
 * persisting the result as interview history for the requesting user.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AiQuestionService {

    private final GeminiPromptBuilder promptBuilder;
    private final GeminiClient geminiClient;
    private final AiResponseParser responseParser;
    private final InterviewHistoryRepository historyRepository;
    private final UserRepository userRepository;
    private final JsonConverter jsonConverter;

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Transactional
    public GenerateResponse generateQuestions(Long userId, GenerateRequest request) {
        System.out.println("========== AI SERVICE CALLED ==========");
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        log.info("Generating questions for user={}, tech={}, difficulty={}",
                user.getEmail(), request.getTechnology(), request.getDifficulty());

        String prompt = promptBuilder.buildPrompt(request);
        String rawAiText = geminiClient.generateContent(prompt);
        AiResponseParser.ParsedAiResult parsed = responseParser.parse(rawAiText);

        InterviewHistory history = InterviewHistory.builder()
                .technology(request.getTechnology())
                .difficulty(request.getDifficulty())
                .experience(request.getExperience())
                .questions(jsonConverter.toJson(parsed.qaList()))
                .answers(jsonConverter.toJson(parsed.qaList())) // answers embedded within qaList; kept for schema compatibility
                .tips(jsonConverter.toJson(parsed.tips()))
                .user(user)
                .build();

        InterviewHistory saved = historyRepository.save(history);

        return GenerateResponse.builder()
                .historyId(saved.getId())
                .technology(saved.getTechnology())
                .difficulty(saved.getDifficulty())
                .experience(saved.getExperience())
                .qaList(parsed.qaList())
                .tips(parsed.tips())
                .createdDate(saved.getCreatedDate().format(DATE_FORMAT))
                .build();
    }
}
