
package com.kratharth.indivexa.service;

import com.kratharth.indivexa.entity.Submission;
import com.kratharth.indivexa.model.SubmissionHistoryResponse;
import com.kratharth.indivexa.repository.SubmissionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;

    public SubmissionService(SubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }

    public Submission createSubmission(Submission submission) {

        submission.setStatus("PENDING");
        submission.setSubmittedAt(LocalDateTime.now());

        return submissionRepository.save(submission);
    }

    public Submission saveSubmission(Submission submission) {

        if (submission.getSubmittedAt() == null) {
            submission.setSubmittedAt(LocalDateTime.now());
        }

        return submissionRepository.save(submission);
    }

    public List<Submission> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    public List<Submission> getSubmissionsByUserId(Long userId) {
        return submissionRepository.findByUserIdOrderByIdDesc(userId);
    }

    public List<SubmissionHistoryResponse> getSubmissionHistory(Long userId) {

        List<Submission> submissions =
                submissionRepository.findByUserIdOrderByIdDesc(userId);

        return submissions.stream()
                .map(submission -> new SubmissionHistoryResponse(
                        submission.getId(),
                        submission.getProblem().getId(),
                        submission.getProblem().getTitle(),
                        submission.getProblem().getDifficulty(),
                        submission.getStatus(),
                        submission.getLanguage(),
                        submission.getSubmittedAt(),
                        submission.getOutput()
                ))
                .toList();
    }

    public Submission getSubmissionById(Long id) {
        return submissionRepository.findById(id).orElse(null);
    }
}

