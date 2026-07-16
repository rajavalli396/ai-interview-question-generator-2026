package com.interviewgen.app.controller;

import com.interviewgen.app.dto.HistoryResponse;
import com.interviewgen.app.security.CustomUserDetails;
import com.interviewgen.app.service.HistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Exposes endpoints to view and delete a user's saved interview history.
 * All endpoints require authentication and are scoped to the current user only.
 */
@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
public class HistoryController {

    private final HistoryService historyService;

    @GetMapping
    public ResponseEntity<List<HistoryResponse>> getHistory(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<HistoryResponse> history = historyService.getHistoryForUser(userDetails.getUserId());
        return ResponseEntity.ok(history);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHistory(@AuthenticationPrincipal CustomUserDetails userDetails,
                                               @PathVariable Long id) {
        historyService.deleteHistory(id, userDetails.getUserId());
        return ResponseEntity.noContent().build();
    }
}
