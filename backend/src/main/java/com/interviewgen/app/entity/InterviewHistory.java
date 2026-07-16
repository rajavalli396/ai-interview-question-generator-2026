package com.interviewgen.app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Represents a single AI-generated interview question set that a user has saved.
 * questions / answers / tips are stored as JSON text so that a variable number
 * of Q&A pairs and tips can be persisted without extra join tables.
 */
@Entity
@Table(name = "interview_history")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterviewHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String technology;

    @Column(nullable = false, length = 30)
    private String difficulty;

    @Column(nullable = false, length = 30)
    private String experience;

    @Lob
    @Column(name = "questions", columnDefinition = "LONGTEXT")
    private String questions;

    @Lob
    @Column(name = "answers", columnDefinition = "LONGTEXT")
    private String answers;

    @Lob
    @Column(name = "tips", columnDefinition = "LONGTEXT")
    private String tips;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDateTime.now();
    }
}
