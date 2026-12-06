package com.sharecare.sharecare.controller;


import com.sharecare.sharecare.dto.CreateGroupRequest;
import com.sharecare.sharecare.dto.GroupResponse;
import com.sharecare.sharecare.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupService groupService;

    @GetMapping
    public ResponseEntity<List<GroupResponse>> getAllGroups(){
        return ResponseEntity.ok(groupService.getAllGroups());
    }


    @PostMapping
    public ResponseEntity<GroupResponse> createGroup(@Valid @RequestBody CreateGroupRequest group){
        return ResponseEntity.status(HttpStatus.CREATED).body(groupService.createGroup(group));
    }

    @PutMapping("/{groupId}/members/{userId}")
    public ResponseEntity<GroupResponse> addUserToGroup(@PathVariable Integer groupId, @PathVariable Integer userId){
        return ResponseEntity.status(HttpStatus.CREATED).body(groupService.addMemberToGroup(groupId, userId));
    }

    @DeleteMapping("/{groupId}/members/{userId}")
    public ResponseEntity<GroupResponse> removeUserFromGroup(@PathVariable Integer groupId, @PathVariable Integer userId){
        return ResponseEntity.status(HttpStatus.OK).body(groupService.removeMemberFromGroup(groupId, userId));
    }



}
