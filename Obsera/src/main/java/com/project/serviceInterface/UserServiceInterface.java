package com.project.serviceInterface;

import com.project.dto.RegisterUserRequest;
import com.project.dto.UpdateUserRequest;
import com.project.dto.UserResponse;
import com.project.entity.User;
import org.springframework.stereotype.Service;

@Service
public interface UserServiceInterface {
    UserResponse registerUser(RegisterUserRequest registerUserRequest);
    UserResponse retreiveUser(String username);
    UserResponse updateUser(UpdateUserRequest updateUserRequest);
    String deleteUser(String username);
    String updateUsername(String username, String updatedUsername);
    String updateUserEmail(String username, String updatedUserEmail);
    String updateUserFullName(String username, String updatedUserFullName);
    String updatePassword(String username, String updatedPassword);
}
