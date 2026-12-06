package com.sharecare.sharecare.service;


import com.sharecare.sharecare.dto.CreateGroupRequest;
import com.sharecare.sharecare.dto.GroupResponse;
import com.sharecare.sharecare.dto.UserResponse;
import com.sharecare.sharecare.exception.ConflictException;
import com.sharecare.sharecare.exception.ResourceNotFoundException;
import com.sharecare.sharecare.model.Group;
import com.sharecare.sharecare.model.User;
import com.sharecare.sharecare.repository.GroupRepository;
import com.sharecare.sharecare.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groups;
    private final UserRepository users;

    public List<GroupResponse> getAllGroups(){
        return groups.findAll().stream().map(GroupResponse::from).toList();
    }

    public GroupResponse createGroup(CreateGroupRequest request){
        Group newGroup = Group.builder().name(request.name()).description(request.description()).build();

        Group savedGroup = groups.save(newGroup);

        return GroupResponse.from(savedGroup);
    }

    public List<GroupResponse> findAllGroupsOfUser(Integer userId){
        if(!users.existsById(userId)){
            throw new ResourceNotFoundException("No user with id: "+userId+" found");
        }

        List<Group> foundGroups = groups.findByMembersId(userId);

        return foundGroups.stream().map(GroupResponse::from).toList();
    }

    @Transactional
    public GroupResponse addMemberToGroup(Integer groupId, Integer userId){

        User user = users.findById(userId).orElseThrow(()-> new ResourceNotFoundException("No user with such id found"));
        Group group = groups.findById(groupId).orElseThrow(()-> new ResourceNotFoundException("No such group found"));

        if(group.getMembers().contains(user)){
            throw new ConflictException("user already in the group");
        }

        group.getMembers().add(user);
        Group savedGroup = groups.save(group);

        return GroupResponse.from(savedGroup);


    }

    @Transactional
    public GroupResponse removeMemberFromGroup(Integer groupId, Integer userId){
        User user = users.findById(userId).orElseThrow(()-> new ResourceNotFoundException("No such user"));
        Group group = groups.findById(groupId).orElseThrow(()-> new ResourceNotFoundException("No such group"));

        if(!group.getMembers().contains(user)){
            throw new ConflictException("User is not in this group");
        }

        group.getMembers().remove(user);
        Group savedGroup = groups.save(group);

        return GroupResponse.from(savedGroup);


    }
}
