package com.example.farmfresh.model;

public class Review {
    private String reviewerName;
    private float rating;
    private String comment;
    private String reviewerImage;

    public Review(String reviewerName, float rating, String comment, String reviewerImage) {
        this.reviewerName = reviewerName;
        this.rating = rating;
        this.comment = comment;
        this.reviewerImage = reviewerImage;
    }

    public String getReviewerName() {
        return reviewerName;
    }

    public float getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    public String getReviewerImage() {
        return reviewerImage;
    }
}