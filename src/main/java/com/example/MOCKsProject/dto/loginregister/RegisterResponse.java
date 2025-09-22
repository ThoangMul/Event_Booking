package com.example.MOCKsProject.dto.loginregister;

public class RegisterResponse  {
    private Long userId;
    private String fullName;
    private String email;

    public RegisterResponse(Long userId, String fullName, String email) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
    }

    public Long getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }
}
