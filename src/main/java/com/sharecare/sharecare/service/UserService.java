package com.sharecare.sharecare.service;

import com.sharecare.sharecare.dto.CreateUserRequest;
import com.sharecare.sharecare.dto.UserResponse;
import com.sharecare.sharecare.model.User;
import com.sharecare.sharecare.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository users;

    public UserResponse createUser(CreateUserRequest user){
        if(users.existsByEmail(user.email())){
            throw new IllegalArgumentException("User with this email already exists");
        }
        User newUser = User.builder().email(user.email()).name(user.name()).build();

        User savedUser = users.save(newUser);

        return UserResponse.from(savedUser);
    }

    public UserResponse findUserById(Integer id){
        User foundUser = users.findById(id).orElseThrow(() -> new IllegalArgumentException("No such user found with id " + id) );
        return UserResponse.from(foundUser);
    }

    public List<UserResponse> findAllUsers(){
        return users.findAll().stream().map(UserResponse::from).toList();
    }

}
