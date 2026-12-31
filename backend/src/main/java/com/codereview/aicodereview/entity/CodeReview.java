
package com.codereview.aicodereview.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "code_reviews")
public class CodeReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String sourceCode;

    @Column(columnDefinition = "TEXT")
    private String compilerReport;

    @Column(columnDefinition = "TEXT")
    private String staticAnalysisReport;

    @Column(columnDefinition = "TEXT")
    private String reviewResult;

    private String language = "Java";

    private LocalDateTime createdAt;

    public CodeReview() {
    }

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSourceCode() {
        return sourceCode;
    }

    public void setSourceCode(String sourceCode) {
        this.sourceCode = sourceCode;
    }

    public String getCompilerReport() {
        return compilerReport;
    }

    public void setCompilerReport(String compilerReport) {
        this.compilerReport = compilerReport;
    }

    public String getStaticAnalysisReport() {
        return staticAnalysisReport;
    }

    public void setStaticAnalysisReport(String staticAnalysisReport) {
        this.staticAnalysisReport = staticAnalysisReport;
    }

    public String getReviewResult() {
        return reviewResult;
    }

    public void setReviewResult(String reviewResult) {
        this.reviewResult = reviewResult;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
