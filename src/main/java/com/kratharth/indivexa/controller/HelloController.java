package com.kratharth.indivexa.controller;

import com.kratharth.indivexa.model.CodeReviewIssue;
import com.kratharth.indivexa.model.CodeReviewRequest;
import com.kratharth.indivexa.model.CodeReviewResponse;
import com.kratharth.indivexa.service.CodeReviewService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {

    private final CodeReviewService codeReviewService;

    public HelloController(CodeReviewService codeReviewService) {
        this.codeReviewService = codeReviewService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "AI Code Reviewer is running!";
    }

   @PostMapping("/review")
public CodeReviewResponse reviewCode(@RequestBody CodeReviewRequest request) {

    List<CodeReviewIssue> issues =
            codeReviewService.reviewCode(request.getCode());

    return new CodeReviewResponse(issues);
}
}