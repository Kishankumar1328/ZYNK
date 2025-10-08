package com.example.Zynk.DTO;

class UserLeaveRequest {
    private Long userId;

    public UserLeaveRequest() {}

    public UserLeaveRequest(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
