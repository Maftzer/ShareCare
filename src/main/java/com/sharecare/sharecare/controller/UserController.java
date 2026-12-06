package com.sharecare.sharecare.controller;

import com.sharecare.sharecare.dto.CreateUserRequest;
import com.sharecare.sharecare.dto.GroupResponse;
import com.sharecare.sharecare.dto.UserResponse;
import com.sharecare.sharecare.model.User;
import com.sharecare.sharecare.service.GroupService;
import com.sharecare.sharecare.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jdk.jfr.Name;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor

@RestController
@RequestMapping("/api/users")


public class UserController {
    private final UserService userService;
    private final GroupService groupService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return ResponseEntity.ok(userService.findAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Integer id){
        return ResponseEntity.ok(userService.findUserById(id));

    }

    @PostMapping
    public ResponseEntity<UserResponse> createNewUser(@Valid @RequestBody CreateUserRequest user){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));
    }

    @GetMapping("/{userId}/groups")
    public ResponseEntity<List<GroupResponse>> getAllGroupsOfUser(@PathVariable Integer userId){
        return ResponseEntity.ok(groupService.findAllGroupsOfUser(userId));
    }

}
