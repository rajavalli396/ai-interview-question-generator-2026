package com.interviewgen.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenerateResponse {
    private Long historyId;
    private String technology;
    private String difficulty;
    private String experience;
    private List<QuestionAnswerDto> qaList;
    private List<String> tips;
    private String createdDate;
}
