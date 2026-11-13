package com.kratharth.indivexa.model;

import java.util.List;

public class CodeReviewResponse {

    private List<CodeReviewIssue> issues;

    public CodeReviewResponse(List<CodeReviewIssue> issues) {
        this.issues = issues;
    }

    public List<CodeReviewIssue> getIssues() {
        return issues;
    }
}