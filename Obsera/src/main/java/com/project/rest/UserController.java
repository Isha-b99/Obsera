package com.project.rest;

import com.project.dto.RegisterUserRequest;
import com.project.dto.UserResponse;
import com.project.entity.User;
import com.project.enums.Role;
import com.project.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponse> registerUser(@RequestBody RegisterUserRequest registerUserRequest){
        registerUserRequest.setRole(Role.USER);
        UserResponse userResponse = userService.registerUser(registerUserRequest);
        return new ResponseEntity<UserResponse>(userResponse, HttpStatus.CREATED);
    }

    @GetMapping("/retrieveUser/{username}")
    public ResponseEntity<UserResponse> retrieveUser(@PathVariable String username){
        UserResponse retrievedUser = userService.retreiveUser(username);
        return new ResponseEntity<UserResponse>(retrievedUser,HttpStatus.OK);
    }

    @DeleteMapping("/deleteUser/{username}")
    public ResponseEntity<String> deleteUser(@PathVariable String username){
        String deletionMsg = userService.deleteUser(username);
        return new ResponseEntity<String>(deletionMsg,HttpStatus.OK);
    }

}
