package com.example.farmfresh.model;

public class ApiResponse {

    private boolean success;
    private String message;
    private int user_id;
    private String role;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public int getUserId() {
        return user_id;
    }

    public String getRole() {
        return role;
    }
}
