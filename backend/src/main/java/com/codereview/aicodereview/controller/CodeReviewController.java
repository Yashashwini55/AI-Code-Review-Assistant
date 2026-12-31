

package com.codereview.aicodereview.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.codereview.aicodereview.dto.CodeReviewRequest;
import com.codereview.aicodereview.dto.CodeReviewResponse;
import com.codereview.aicodereview.service.CodeReviewService;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = {
    "http://localhost:5173",
    "https://ai-code-review-assistant-virid.vercel.app",
    "https://ai-code-review-assistant-git-main-yashashwini55.vercel.app"
})
public class CodeReviewController {

    private final CodeReviewService codeReviewService;

    public CodeReviewController(CodeReviewService codeReviewService) {
        this.codeReviewService = codeReviewService;
    }

    // Create a new code review
    @PostMapping
    public ResponseEntity<CodeReviewResponse> createReview(
            @RequestBody CodeReviewRequest request) {

        CodeReviewResponse response =
                codeReviewService.createReview(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all reviews
    @GetMapping
    public ResponseEntity<List<CodeReviewResponse>> getAllReviews() {

        return ResponseEntity.ok(
                codeReviewService.getAllReviews()
        );
    }

    // Get review by ID
    @GetMapping("/{id}")
    public ResponseEntity<CodeReviewResponse> getReviewById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                codeReviewService.getReviewById(id)
        );
    }

    // Delete review by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(
            @PathVariable Long id) {

        codeReviewService.deleteReview(id);

        return ResponseEntity.noContent().build();
    }
}
