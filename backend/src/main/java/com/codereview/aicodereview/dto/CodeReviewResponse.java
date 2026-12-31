
package com.codereview.aicodereview.dto;

import java.time.LocalDateTime;

public class CodeReviewResponse {

    private Long id;
    private String title;
    private String sourceCode;
    private String compilerReport;
    private String staticAnalysisReport;
    private String reviewResult;
    private String language;
    private LocalDateTime createdAt;

    public CodeReviewResponse() {
    }

    public CodeReviewResponse(
            Long id,
            String title,
            String sourceCode,
            String compilerReport,
            String staticAnalysisReport,
            String reviewResult,
            String language,
            LocalDateTime createdAt) {

        this.id = id;
        this.title = title;
        this.sourceCode = sourceCode;
        this.compilerReport = compilerReport;
        this.staticAnalysisReport = staticAnalysisReport;
        this.reviewResult = reviewResult;
        this.language = language;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSourceCode() {
        return sourceCode;
    }

    public String getCompilerReport() {
        return compilerReport;
    }

    public String getStaticAnalysisReport() {
        return staticAnalysisReport;
    }

    public String getReviewResult() {
        return reviewResult;
    }

    public String getLanguage() {
        return language;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
