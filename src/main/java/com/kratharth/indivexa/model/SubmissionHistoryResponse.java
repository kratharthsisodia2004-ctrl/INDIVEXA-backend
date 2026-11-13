package com.kratharth.indivexa.model;

import java.time.LocalDateTime;

public class SubmissionHistoryResponse {

    private Long submissionId;
    private Long problemId;
    private String problemTitle;
    private String difficulty;
    private String status;
    private String language;
    private LocalDateTime submittedAt;
    private String output;

    public SubmissionHistoryResponse(
            Long submissionId,
            Long problemId,
            String problemTitle,
            String difficulty,
            String status,
            String language,
            LocalDateTime submittedAt,
            String output) {

        this.submissionId = submissionId;
        this.problemId = problemId;
        this.problemTitle = problemTitle;
        this.difficulty = difficulty;
        this.status = status;
        this.language = language;
        this.submittedAt = submittedAt;
        this.output = output;
    }

    public Long getSubmissionId() {
        return submissionId;
    }

    public Long getProblemId() {
        return problemId;
    }

    public String getProblemTitle() {
        return problemTitle;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getStatus() {
        return status;
    }

    public String getLanguage() {
        return language;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public String getOutput() {
        return output;
    }
}