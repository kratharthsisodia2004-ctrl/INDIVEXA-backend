
package com.kratharth.indivexa.controller;

import com.kratharth.indivexa.entity.User;
import com.kratharth.indivexa.model.ProfileResponse;
import com.kratharth.indivexa.repository.SubmissionRepository;
import com.kratharth.indivexa.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    private final UserRepository userRepository;
    private final SubmissionRepository submissionRepository;

    public ProfileController(
            UserRepository userRepository,
            SubmissionRepository submissionRepository) {
        this.userRepository = userRepository;
        this.submissionRepository = submissionRepository;
    }

    @GetMapping("/{userId}")
    public ProfileResponse getProfile(
            @PathVariable Long userId,
            Authentication authentication) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        User currentUser = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "User not found"));

        if (!currentUser.getId().equals(userId)
                && !user.isProfilePublic()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "This profile is private");
        }

        long totalSubmissions =
                submissionRepository.countByUserId(userId);

        long acceptedSubmissions =
                submissionRepository.countByUserIdAndStatus(
                        userId, "ACCEPTED");

        long problemsSolved =
                submissionRepository.countDistinctSolvedProblems(userId);

        long easySolved =
                submissionRepository.countSolvedByDifficulty(userId, "EASY");

        long mediumSolved =
                submissionRepository.countSolvedByDifficulty(userId, "MEDIUM");

        long hardSolved =
                submissionRepository.countSolvedByDifficulty(userId, "HARD");

        double acceptanceRate = 0.0;

        if (totalSubmissions > 0) {
            acceptanceRate = Math.round(
                    ((double) acceptedSubmissions / totalSubmissions)
                            * 10000.0
            ) / 100.0;
        }

        return new ProfileResponse(
                user.getId(),
                user.getUsername(),
                user.getRating(),
                totalSubmissions,
                acceptedSubmissions,
                problemsSolved,
                easySolved,
                mediumSolved,
                hardSolved,
                acceptanceRate
        );
    }
}
