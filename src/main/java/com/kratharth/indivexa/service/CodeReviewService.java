package com.kratharth.indivexa.service;

import com.kratharth.indivexa.model.CodeReviewIssue;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CodeReviewService {

    public List<CodeReviewIssue> reviewCode(String code) {

        List<CodeReviewIssue> issues = new ArrayList<>();

        String[] lines = code.split("\\r?\\n");

        for (int i = 0; i < lines.length; i++) {

            String line = lines[i];

            if (line.contains("System.out.println")) {
                issues.add(new CodeReviewIssue(
                        "Avoid System.out.println in production code. Use proper logging instead.",
                        "WARNING",
                        i + 1
                ));
            }

            if (line.contains("TODO")) {
                issues.add(new CodeReviewIssue(
                        "Remove TODO comments before production.",
                        "INFO",
                        i + 1
                ));
            }
        }

        return issues;
    }
}