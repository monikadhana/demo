package com.demo.controller;

import com.demo.request.UserRequest;
import com.demo.response.UserResponse;
import com.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserResponse> create(@RequestBody UserRequest request){
        UserResponse response = userService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/getAllUsers")
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        List<UserResponse> response = userService.getAllUsers();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/getUsers/{id}")
    public ResponseEntity<UserResponse> getusers(@PathVariable Long id){
        UserResponse response = userService.getUsers(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/updateuser/{id}")
    public ResponseEntity<UserResponse> updateUser(@RequestBody UserRequest request,@PathVariable Long id){
        UserResponse response = userService.updateUser(request, id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        String response = userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
