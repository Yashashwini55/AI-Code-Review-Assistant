package com.codereview.aicodereview.service;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.codereview.aicodereview.dto.CodeReviewRequest;
import com.codereview.aicodereview.dto.CodeReviewResponse;
import com.codereview.aicodereview.entity.CodeReview;
import com.codereview.aicodereview.repository.CodeReviewRepository;

@Service
public class CodeReviewService {

    private final CodeReviewRepository codeReviewRepository;
    private final GeminiService geminiService;
    private final StaticAnalysisService staticAnalysisService;
    private final JavaCompilerService javaCompilerService;

    public CodeReviewService(
            CodeReviewRepository codeReviewRepository,
            GeminiService geminiService,
            StaticAnalysisService staticAnalysisService,
            JavaCompilerService javaCompilerService) {

        this.codeReviewRepository = codeReviewRepository;
        this.geminiService = geminiService;
        this.staticAnalysisService = staticAnalysisService;
        this.javaCompilerService = javaCompilerService;
    }

    // Create a new code review
    public CodeReviewResponse createReview(CodeReviewRequest request) {

        CodeReview review = new CodeReview();

        review.setTitle(request.getTitle());
        review.setSourceCode(request.getSourceCode());
        review.setLanguage(request.getLanguage());

        // Generate Java compiler report
        String compilerReport = javaCompilerService.compileCode(
                request.getSourceCode()
        );

        // Generate static analysis report
        String staticReport = staticAnalysisService.analyzeCode(
                request.getSourceCode()
        );

        // Generate Gemini AI review
        String aiReview = geminiService.reviewCode(
                request.getSourceCode()
                        + "\n\nJava Compiler Report:\n"
                        + compilerReport
                        + "\n\nStatic Analysis Report:\n"
                        + staticReport
        );

        // Save all reports
        review.setCompilerReport(compilerReport);
        review.setStaticAnalysisReport(staticReport);
        review.setReviewResult(aiReview);

        CodeReview saved = codeReviewRepository.save(review);

        return convertToResponse(saved);
    }

    // Get all reviews
    public List<CodeReviewResponse> getAllReviews() {

        return codeReviewRepository
                .findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get review by ID
    public CodeReviewResponse getReviewById(Long id) {

        CodeReview review = codeReviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Code review not found with ID: " + id
                        )
                );

        return convertToResponse(review);
    }

    // Delete review by ID
    public void deleteReview(Long id) {

        if (!codeReviewRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Code review not found with ID: " + id
            );
        }

        codeReviewRepository.deleteById(id);
    }

    // Convert entity to response DTO
    private CodeReviewResponse convertToResponse(CodeReview review) {

        return new CodeReviewResponse(
                review.getId(),
                review.getTitle(),
                review.getSourceCode(),
                review.getCompilerReport(),
                review.getStaticAnalysisReport(),
                review.getReviewResult(),
                review.getLanguage(),
                review.getCreatedAt()
        );
    }
}
