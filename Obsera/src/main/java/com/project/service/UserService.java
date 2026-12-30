package com.project.service;

import com.project.dto.RegisterUserRequest;
import com.project.entity.User;
import com.project.dto.UserResponse;
import com.project.repository.UserRepository;
import com.project.serviceInterface.UserServiceInterface;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements UserServiceInterface {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse registerUser(RegisterUserRequest registerUserRequest){
        if(userRepository.findByUsername(registerUserRequest.getUsername()).isPresent()){
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setUsername(registerUserRequest.getUsername());
        user.setFullName(registerUserRequest.getFullName());
        user.setUserEmail(registerUserRequest.getUserEmail());
        user.setRole(registerUserRequest.getRole());
        user.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));

        User savedUser = userRepository.save(user);
        return new UserResponse(savedUser.getUserId(), savedUser.getUsername(),savedUser.getUserEmail(),
                savedUser.getRole().name(), savedUser.getFullName(), savedUser.getCreatedAt(),
                savedUser.getUpdatedAt());
    }

    @Override
    public UserResponse retreiveUser(String username) {
        Optional<User> optional = userRepository.findByUsername(username);
        if(optional.isPresent()){
            User retrievedUser = optional.get();
            return new UserResponse(retrievedUser.getUserId(), retrievedUser.getUsername(),retrievedUser.getUserEmail(),
                    retrievedUser.getRole().name(), retrievedUser.getFullName(), retrievedUser.getCreatedAt(),
                    retrievedUser.getUpdatedAt());
        }
        else{
            throw new RuntimeException("User not found!");
        }
    }

//    @Override
//    public String updateUser(User user) {
//        userRepository.save(user);
//        return "Your account is successfully updated.";
//    }
//
    @Override
    public String deleteUser(String username) {
        Optional<User> optional = userRepository.findByUsername(username);
        if(optional.isPresent()){
            Long particularUserId = optional.get().getUserId();
            userRepository.deleteById(particularUserId);
            return "Your account is successfully deleted.";
        }
        else{
            throw new RuntimeException("User not found!");
        }
    }
//
//    @Override
//    public String updateUsername(String username) {
//
//        return "";
//    }
//
//    @Override
//    public String updateUserEmail(String username, String updatedUserEmail) {
//        Optional<User> optional = userRepository.findByUsername(username);
//        if(optional.isPresent()){
//            User particularUser = optional.get();
//            particularUser.setUserEmail(updatedUserEmail);
//            userRepository.save(particularUser);
//            return "UserEmail updated to " + particularUser.getUserEmail();
//        }
//        else{
//            throw new RuntimeException("Update failed");
//        }
//
//    }
//
//    @Override
//    public String updatePassword(String username, String password) {
//        Optional<User> optional = userRepository.findByUsername(username);
//        if(optional.isPresent()){
//            User particularUser = optional.get();
//            particularUser.setPassword(passwordEncoder.encode(password));
//            userRepository.save(particularUser);
//            return "Password updated successfully!";
//        }
//        else{
//            throw new RuntimeException("Update failed");
//        }
//    }

}
