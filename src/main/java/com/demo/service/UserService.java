package com.demo.service;

import com.demo.entity.User;
import com.demo.repository.UserRepository;
import com.demo.request.UserRequest;
import com.demo.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserResponse create(UserRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("User already exist");
        }
        User user = User.builder()
                .name(request.getName())
                .age(request.getAge())
                .email(request.getEmail())
                .build();
        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    public List<UserResponse> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public UserResponse getUsers(Long id){
        if(!userRepository.existsById(id)){
            throw new RuntimeException("User not found");
        }
        User user = userRepository.getById(id);
        return mapToResponse(user);
    }

    public UserResponse updateUser(UserRequest request, Long id){
        if(!userRepository.existsById(id)){
            throw new RuntimeException("User not found");
        }
        User user = User.builder()
                .name(request.getName())
                .age(request.getAge())
                .email(request.getEmail())
                .build();
        UserResponse response = UserResponse.builder()
                .userId(id)
                .name(user.getName())
                .age(user.getAge())
                .email(user.getEmail())
                .build();
        return response;
    }

    public String deleteUser(Long id){
        if(!userRepository.existsById(id)){
           throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
        return "user deleted by id "+id;
    }


    public UserResponse mapToResponse(User response){
        UserResponse userResponse = UserResponse.builder()
                .userId(response.getUserId())
                .name(response.getName())
                .age(response.getAge())
                .email(response.getEmail())
                .build();
        return userResponse;
    }
}
