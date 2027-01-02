package com.project.rest;

import com.project.dto.user.RegisterUserRequest;
import com.project.dto.user.UpdateUserRequest;
import com.project.dto.user.UserResponse;
import com.project.enums.Role;
import com.project.service.UserService;
import com.project.serviceInterface.UserServiceInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserServiceInterface userService;

    public UserController(UserServiceInterface userService) {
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

    @PutMapping("/updateUser")
    public ResponseEntity<UserResponse> updateUser(@RequestBody UpdateUserRequest updateUserRequest){
        UserResponse updatedUser = userService.updateUser(updateUserRequest);
        return new ResponseEntity<>(updatedUser,HttpStatus.OK);
    }

    @PatchMapping("/updateUsername/{username}/{updatedUsername}")
    public ResponseEntity<String> updateUsername(@PathVariable String username,
                                                 @PathVariable String updatedUsername){
        String updationMsg = userService.updateUsername(username, updatedUsername);
        return new ResponseEntity<>(updationMsg,HttpStatus.OK);
    }

    @PatchMapping("/updateUserEmail/{username}/{updatedUserEmail}")
    public ResponseEntity<String> updateUserEmail(@PathVariable String username,
                                                 @PathVariable String updatedUserEmail){
        String updationMsg = userService.updateUserEmail(username, updatedUserEmail);
        return new ResponseEntity<>(updationMsg,HttpStatus.OK);
    }

    @PatchMapping("/updateUserFullName/{username}/{updatedUserFullName}")
    public ResponseEntity<String> updateUserFullName(@PathVariable String username,
                                                  @PathVariable String updatedUserFullName){
        String updationMsg = userService.updateUserFullName(username, updatedUserFullName);
        return new ResponseEntity<>(updationMsg,HttpStatus.OK);
    }

    @PatchMapping("/updatePassword/{username}/{updatedPassword}")
    public ResponseEntity<String> updatePassword(@PathVariable String username,
                                                     @PathVariable String updatedPassword){
        String updationMsg = userService.updatePassword(username, updatedPassword);
        return new ResponseEntity<>(updationMsg,HttpStatus.OK);
    }

}
