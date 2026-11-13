package com.kratharth.indivexa.controller;

import com.kratharth.indivexa.entity.Problem;
import com.kratharth.indivexa.repository.ProblemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/problems")
public class ProblemController {

    private final ProblemRepository problemRepository;

    public ProblemController(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    @PostMapping
    public Problem createProblem(@RequestBody Problem problem) {
        return problemRepository.save(problem);
    }

    @GetMapping
    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }

    @GetMapping("/{id}")
    public Problem getProblem(@PathVariable Long id) {
        return problemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Problem not found"));
    }

    // Get problems by category
    @GetMapping("/category/{category}")
    public List<Problem> getProblemsByCategory(
            @PathVariable String category) {

        return problemRepository.findByCategoryIgnoreCase(category);
    }

    // Get problems by tag
    @GetMapping("/tag/{tag}")
    public List<Problem> getProblemsByTag(
            @PathVariable String tag) {

        return problemRepository.findByTagsContainingIgnoreCase(tag);
    }
}