package com.sharecare.sharecare.dto;

import com.sharecare.sharecare.model.User;

import java.time.LocalDateTime;

public record UserResponse(Integer id, String name, String email, LocalDateTime createdAt) {
    public static UserResponse from(User u){
        return new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getCreatedAt());
    }
}
