package com.example.Zynk.DTO;

// UserJoinRequest.java
public class UserJoinRequest {
    private Long userId;

    public UserJoinRequest() {}

    public UserJoinRequest(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}