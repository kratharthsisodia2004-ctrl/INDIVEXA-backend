package com.kratharth.indivexa.controller;

import com.kratharth.indivexa.entity.User;
import com.kratharth.indivexa.model.LeaderboardResponse;
import com.kratharth.indivexa.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/leaderboard")
public class LeaderboardController {

    private final UserRepository userRepository;

    public LeaderboardController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<LeaderboardResponse> getLeaderboard() {

        List<User> users =
                userRepository.findAllByOrderByRatingDesc();

        List<LeaderboardResponse> leaderboard =
                new ArrayList<>();

        int rank = 1;
        int position = 1;
        int previousRating = -1;

        for (User user : users) {

            if (user.getRating() != previousRating) {
                rank = position;
            }

            leaderboard.add(
                    new LeaderboardResponse(
                            rank,
                            user.getId(),
                            user.getUsername(),
                            user.getRating()
                    )
            );

            previousRating = user.getRating();
            position++;
        }

        return leaderboard;
    }
}