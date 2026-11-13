package com.kratharth.indivexa.model;

public class CodeReviewIssue {

    private String message;
    private String severity;
    private int line;
    

    public CodeReviewIssue(String message, String severity, int line) {
        this.message = message;
        this.severity = severity;
        this.line = line;
    }

    public String getMessage() {
        return message;
    }

    public String getSeverity() {
        return severity;
    }

    public int getLine() {
        return line;
    }
}