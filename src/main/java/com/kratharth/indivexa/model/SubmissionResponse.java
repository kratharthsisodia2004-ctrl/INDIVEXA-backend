
package com.kratharth.indivexa.model;

import java.time.LocalDateTime;

public class SubmissionResponse {

    private Long submissionId;
    private Long problemId;
    private String status;
    private String output;
    private String language;
    private LocalDateTime submittedAt;

    public SubmissionResponse(
            Long submissionId,
            Long problemId,
            String status,
            String output,
            String language,
            LocalDateTime submittedAt) {
        this.submissionId = submissionId;
        this.problemId = problemId;
        this.status = status;
        this.output = output;
        this.language = language;
        this.submittedAt = submittedAt;
    }

    public Long getSubmissionId() {
        return submissionId;
    }

    public Long getProblemId() {
        return problemId;
    }

    public String getStatus() {
        return status;
    }

    public String getOutput() {
        return output;
    }

    public String getLanguage() {
        return language;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }
}
