
package com.kratharth.indivexa.model;

public class ProfileResponse {

    private Long userId;
    private String username;
    private int rating;
    private long totalSubmissions;
    private long acceptedSubmissions;
    private long problemsSolved;
    private long easySolved;
    private long mediumSolved;
    private long hardSolved;
    private double acceptanceRate;

    public ProfileResponse(
            Long userId,
            String username,
            int rating,
            long totalSubmissions,
            long acceptedSubmissions,
            long problemsSolved,
            long easySolved,
            long mediumSolved,
            long hardSolved,
            double acceptanceRate) {

        this.userId = userId;
        this.username = username;
        this.rating = rating;
        this.totalSubmissions = totalSubmissions;
        this.acceptedSubmissions = acceptedSubmissions;
        this.problemsSolved = problemsSolved;
        this.easySolved = easySolved;
        this.mediumSolved = mediumSolved;
        this.hardSolved = hardSolved;
        this.acceptanceRate = acceptanceRate;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public int getRating() {
        return rating;
    }

    public long getTotalSubmissions() {
        return totalSubmissions;
    }

    public long getAcceptedSubmissions() {
        return acceptedSubmissions;
    }

    public long getProblemsSolved() {
        return problemsSolved;
    }

    public long getEasySolved() {
        return easySolved;
    }

    public long getMediumSolved() {
        return mediumSolved;
    }

    public long getHardSolved() {
        return hardSolved;
    }

    public double getAcceptanceRate() {
        return acceptanceRate;
    }
}
