
package com.kratharth.indivexa.controller;

import com.kratharth.indivexa.entity.Problem;
import com.kratharth.indivexa.entity.Submission;
import com.kratharth.indivexa.entity.User;
import com.kratharth.indivexa.model.SubmissionHistoryResponse;
import com.kratharth.indivexa.model.SubmissionResponse;
import com.kratharth.indivexa.repository.ProblemRepository;
import com.kratharth.indivexa.repository.UserRepository;
import com.kratharth.indivexa.service.JudgeService;
import com.kratharth.indivexa.service.SubmissionService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/submissions")
public class SubmissionController {

    private final SubmissionService submissionService;
    private final JudgeService judgeService;
    private final UserRepository userRepository;
    private final ProblemRepository problemRepository;

    public SubmissionController(
            SubmissionService submissionService,
            JudgeService judgeService,
            UserRepository userRepository,
            ProblemRepository problemRepository) {
        this.submissionService = submissionService;
        this.judgeService = judgeService;
        this.userRepository = userRepository;
        this.problemRepository = problemRepository;
    }

    @PostMapping
    public SubmissionResponse createSubmission(
            @RequestBody Submission submission,
            Authentication authentication) {

        User user = getAuthenticatedUser(authentication);

        Long problemId = submission.getProblem().getId();

        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Problem not found"));

        submission.setUser(user);
        submission.setProblem(problem);

        Submission savedSubmission =
                submissionService.createSubmission(submission);

        judgeService.judge(savedSubmission);

       Submission result =
        submissionService.getSubmissionById(savedSubmission.getId());

        return new SubmissionResponse(
        result.getId(),
        result.getProblem().getId(),
        result.getStatus(),
        result.getOutput(),
        result.getLanguage(),
        result.getSubmittedAt()
        );
            }

    @PostMapping("/run")
    public SubmissionResponse runCode(
            @RequestBody Submission submission,
            Authentication authentication) {

        User user = getAuthenticatedUser(authentication);

        Long problemId = submission.getProblem().getId();

        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Problem not found"));

        submission.setUser(user);
        submission.setProblem(problem);

        // Judge without saving submission
        judgeService.judge(submission);

       judgeService.judge(submission);

return new SubmissionResponse(
        submission.getId(),
        submission.getProblem().getId(),
        submission.getStatus(),
        submission.getOutput(),
        submission.getLanguage(),
        submission.getSubmittedAt()
);
    }

    // Do not expose every user's full submission records.
    @GetMapping
    public List<Submission> getAllSubmissions() {
        throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, "Access to all submissions is disabled");
    }

    // A user can retrieve only their own submission.
    @GetMapping("/{id}")
   public SubmissionResponse getSubmissionById(
            @PathVariable Long id,
            Authentication authentication) {

        User currentUser = getAuthenticatedUser(authentication);

        Submission submission = submissionService.getSubmissionById(id);

        if (submission == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Submission not found");
        }

        if (!submission.getUser().getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "You cannot access this submission");
        }

     return new SubmissionResponse(
        submission.getId(),
        submission.getProblem().getId(),
        submission.getStatus(),
        submission.getOutput(),
        submission.getLanguage(),
        submission.getSubmittedAt()
);
    }

    // Submission history is private, even when a profile is public.
    @GetMapping("/user/{userId}")
    public List<SubmissionHistoryResponse> getUserSubmissionHistory(
            @PathVariable Long userId,
            Authentication authentication) {

        User currentUser = getAuthenticatedUser(authentication);

        if (!currentUser.getId().equals(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You can only access your own submission history");
        }

        return submissionService.getSubmissionHistory(userId);
    }

    private User getAuthenticatedUser(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Authentication required");
        }

        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "User not found"));
    }
}
