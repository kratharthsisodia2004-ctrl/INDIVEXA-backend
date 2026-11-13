
package com.kratharth.indivexa.model;

public class UserResponse {

    private Long id;
    private String username;
    private int rating;

    public UserResponse(Long id, String username, int rating) {
        this.id = id;
        this.username = username;
        this.rating = rating;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getRating() {
        return rating;
    }
}
