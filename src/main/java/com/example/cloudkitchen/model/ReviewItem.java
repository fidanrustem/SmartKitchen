package com.example.cloudkitchen.model;

import java.time.LocalDateTime;
public class ReviewItem {
    private String username;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt = LocalDateTime.now();

    public ReviewItem() {}

    public ReviewItem(String username, Integer rating, String comment) {
        this.username = username;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = LocalDateTime.now();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }
    // ReviewItem Getters və Setters
}