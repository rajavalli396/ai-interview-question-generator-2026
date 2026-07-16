package com.interviewgen.app.service;

import com.interviewgen.app.dto.HistoryResponse;
import com.interviewgen.app.entity.InterviewHistory;
import com.interviewgen.app.exception.ResourceNotFoundException;
import com.interviewgen.app.repository.InterviewHistoryRepository;
import com.interviewgen.app.util.JsonConverter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class HistoryService {

    private final InterviewHistoryRepository historyRepository;
    private final JsonConverter jsonConverter;

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Transactional(readOnly = true)
    public List<HistoryResponse> getHistoryForUser(Long userId) {
        List<InterviewHistory> historyList = historyRepository.findByUserIdOrderByCreatedDateDesc(userId);
        return historyList.stream().map(this::toResponse).toList();
    }

    @Transactional
    public void deleteHistory(Long historyId, Long userId) {
        boolean exists = historyRepository.existsByIdAndUserId(historyId, userId);
        if (!exists) {
            throw new ResourceNotFoundException("History record not found or does not belong to this user");
        }
        historyRepository.deleteByIdAndUserId(historyId, userId);
        log.info("Deleted history id={} for user={}", historyId, userId);
    }

    private HistoryResponse toResponse(InterviewHistory history) {
        return HistoryResponse.builder()
                .id(history.getId())
                .technology(history.getTechnology())
                .difficulty(history.getDifficulty())
                .experience(history.getExperience())
                .qaList(jsonConverter.toQuestionAnswerList(history.getQuestions()))
                .tips(jsonConverter.toStringList(history.getTips()))
                .createdDate(history.getCreatedDate().format(DATE_FORMAT))
                .build();
    }
}
