package com.sharecare.sharecare.dto;

import com.sharecare.sharecare.model.Group;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public record GroupResponse(Integer id, String name, String description, LocalDateTime createdAt, Set<UserResponse> members) {
    public static GroupResponse from(Group g){
        return new GroupResponse(g.getId(), g.getName(), g.getDescription(), g.getCreatedAt(), g.getMembers().stream().map(UserResponse::from).collect(Collectors.toSet()));
    }
}
