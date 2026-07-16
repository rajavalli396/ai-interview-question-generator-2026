package com.interviewgen.app.repository;

import com.interviewgen.app.entity.InterviewHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterviewHistoryRepository extends JpaRepository<InterviewHistory, Long> {

    List<InterviewHistory> findByUserIdOrderByCreatedDateDesc(Long userId);

    boolean existsByIdAndUserId(Long id, Long userId);

    void deleteByIdAndUserId(Long id, Long userId);
}
