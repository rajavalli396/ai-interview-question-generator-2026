package com.interviewgen.app.controller;

import com.interviewgen.app.dto.GenerateRequest;
import com.interviewgen.app.dto.GenerateResponse;
import com.interviewgen.app.security.CustomUserDetails;
import com.interviewgen.app.service.AiQuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiQuestionService aiQuestionService;

    @PostMapping("/generate")
    public ResponseEntity<GenerateResponse> generate(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody GenerateRequest request) {

        System.out.println("========== AI CONTROLLER CALLED ==========");
        System.out.println("User Details = " + userDetails);

        GenerateResponse response =
                aiQuestionService.generateQuestions(userDetails.getUserId(), request);

        return ResponseEntity.ok(response);
    }
}