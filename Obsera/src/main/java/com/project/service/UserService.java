package com.project.service;

import com.project.dto.user.RegisterUserRequest;
import com.project.dto.user.UpdateUserRequest;
import com.project.entity.Bucket;
import com.project.entity.User;
import com.project.dto.user.UserResponse;
import com.project.repository.UserRepository;
import com.project.serviceInterface.UserServiceInterface;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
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

        List<Bucket> buckets = registerUserRequest.getBuckets();
        if(buckets != null){
            for(Bucket bucket : buckets){
                bucket.setUser(user);
            }

            user.setBuckets(buckets);
        }

        User savedUser = userRepository.save(user);
        return new UserResponse(savedUser.getUserId(), savedUser.getUsername(),savedUser.getUserEmail(),
                savedUser.getRole().name(), savedUser.getFullName(), savedUser.getCreatedAt(),
                savedUser.getUpdatedAt(), savedUser.getBuckets());
    }

    @Override
    public UserResponse retreiveUser(String username) {
        Optional<User> optional = userRepository.findByUsername(username);
        if(optional.isPresent()){
            User retrievedUser = optional.get();
            return new UserResponse(retrievedUser.getUserId(), retrievedUser.getUsername(),
                    retrievedUser.getUserEmail(), retrievedUser.getRole().name(), retrievedUser.getFullName(),
                    retrievedUser.getCreatedAt(), retrievedUser.getUpdatedAt(), retrievedUser.getBuckets());
        }
        else{
            throw new RuntimeException("User not found!");
        }
    }

    @Override
    public UserResponse updateUser(UpdateUserRequest updateUserRequest) {
        Optional<User> optional = userRepository.findById(updateUserRequest.getId());
        if(optional.isPresent()){
            User particularUser = optional.get();
            particularUser.setUsername(updateUserRequest.getUsername());
            particularUser.setFullName(updateUserRequest.getFullName());
            particularUser.setUserEmail(updateUserRequest.getUserEmail());
            particularUser.setPassword(passwordEncoder.encode(updateUserRequest.getPassword()));
            User updatedUser = userRepository.save(particularUser);
            return new UserResponse(updatedUser.getUserId(), updatedUser.getUsername(),
                    updatedUser.getUserEmail(), updatedUser.getRole().name(), updatedUser.getFullName(),
                    updatedUser.getCreatedAt(), updatedUser.getUpdatedAt());
        }
        else{
            throw new RuntimeException("User not found!");
        }
    }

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

    @Override
    public String updateUsername(String username, String updatedUsername) {
        Optional<User> optional = userRepository.findByUsername(username);
        if(optional.isPresent()){
            User particularUser = optional.get();
            particularUser.setUsername(updatedUsername);
            User updatedUser = userRepository.save(particularUser);
            return "Username updated to " + updatedUser.getUsername();
        }
        else{
            throw new RuntimeException("User not found!");
        }
    }

    @Override
    public String updateUserEmail(String username, String updatedUserEmail) {
        Optional<User> optional = userRepository.findByUsername(username);
        if(optional.isPresent()){
            User particularUser = optional.get();
            particularUser.setUserEmail(updatedUserEmail);
            User updatedUser = userRepository.save(particularUser);
            return "UserEmail updated to " + updatedUser.getUserEmail();
        }
        else{
            throw new RuntimeException("Update failed");
        }
    }

    @Override
    public String updateUserFullName(String username, String updatedUserFullName) {
        Optional<User> optional = userRepository.findByUsername(username);
        if(optional.isPresent()){
            User particularUser = optional.get();
            particularUser.setFullName(updatedUserFullName);
            User updatedUser = userRepository.save(particularUser);
            return "User full name updated to " + updatedUser.getFullName();
        }
        else{
            throw new RuntimeException("Update failed");
        }
    }

    @Override
    public String updatePassword(String username, String updatedPassword) {
        Optional<User> optional = userRepository.findByUsername(username);
        if(optional.isPresent()){
            User particularUser = optional.get();
            particularUser.setPassword(passwordEncoder.encode(updatedPassword));
            userRepository.save(particularUser);
            return "Password updated successfully!";
        }
        else{
            throw new RuntimeException("Update failed");
        }
    }

}
