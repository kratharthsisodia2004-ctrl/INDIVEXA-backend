package com.kratharth.indivexa.controller;

import com.kratharth.indivexa.entity.Problem;
import com.kratharth.indivexa.entity.TestCase;
import com.kratharth.indivexa.repository.ProblemRepository;
import com.kratharth.indivexa.repository.TestCaseRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/problems/{problemId}/test-cases")
public class TestCaseController {

    private final TestCaseRepository testCaseRepository;
    private final ProblemRepository problemRepository;

    public TestCaseController(
            TestCaseRepository testCaseRepository,
            ProblemRepository problemRepository) {

        this.testCaseRepository = testCaseRepository;
        this.problemRepository = problemRepository;
    }

    @PostMapping
    public TestCase createTestCase(
            @PathVariable Long problemId,
            @RequestBody TestCase testCase) {

        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() ->
                        new RuntimeException("Problem not found"));

        testCase.setProblem(problem);

        return testCaseRepository.save(testCase);
    }

    @GetMapping
    public List<TestCase> getTestCases(
            @PathVariable Long problemId) {

        return testCaseRepository.findByProblemId(problemId);
    }
}