package com.project.service;

import com.project.dto.user.RegisterUserRequest;
import com.project.dto.user.UpdateUserRequest;
import com.project.entity.Bucket;
import com.project.entity.User;
import com.project.dto.user.UserResponse;
import com.project.repository.UserRepository;
import com.project.serviceInterface.UserServiceInterface;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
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

        User particularUser = getParticularUser(username);

        return new UserResponse(particularUser.getUserId(), particularUser.getUsername(),
                particularUser.getUserEmail(), particularUser.getRole().name(), particularUser.getFullName(),
                particularUser.getCreatedAt(), particularUser.getUpdatedAt(), particularUser.getBuckets());
    }


    @Override
    public UserResponse updateUser(UpdateUserRequest request) {

        String tokenExtractedUsername = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository
                .findByUsername(tokenExtractedUsername)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        if(!user.getUserId().equals(request.getId())){
            throw new AccessDeniedException("Access Denied!");
        }


        if (userRepository.existsByUsernameAndUserIdNot(request.getUsername(), user.getUserId())) {
            throw new RuntimeException("Username already exists!");
        }

        if (userRepository.existsByUserEmailAndUserIdNot(request.getUserEmail(), user.getUserId())) {
            throw new RuntimeException("Email already exists!");
        }

        user.setUsername(request.getUsername());
        user.setFullName(request.getFullName());
        user.setUserEmail(request.getUserEmail());

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        User updatedUser = userRepository.save(user);

        return new UserResponse(
                updatedUser.getUserId(),
                updatedUser.getUsername(),
                updatedUser.getUserEmail(),
                updatedUser.getRole().name(),
                updatedUser.getFullName(),
                updatedUser.getCreatedAt(),
                updatedUser.getUpdatedAt()
        );
    }


    @Override
    public String deleteUser(String username) {

        User particularUser = getParticularUser(username);

        userRepository.delete(particularUser);
        return "Your account is successfully deleted.";
    }


    @Override
    public String updateUsername(String username, String updatedUsername) {

        User user = getParticularUser(username);

        if (user.getUsername().equals(updatedUsername)) {
            return "Username is unchanged.";
        }

        if (userRepository.existsByUsername(updatedUsername)) {
            throw new RuntimeException("Username already exists!");
        }

        user.setUsername(updatedUsername);
        userRepository.save(user);

        return "Username updated successfully!";
    }


    @Override
    public String updateUserEmail(String username, String updatedUserEmail) {

        User user = getParticularUser(username);

        if (user.getUserEmail().equals(updatedUserEmail)) {
            return "Email is unchanged.";
        }

        if (userRepository.existsByUserEmail(updatedUserEmail)) {
            throw new RuntimeException("Email already exists!");
        }

        user.setUserEmail(updatedUserEmail);
        userRepository.save(user);

        return "Email updated successfully!";
    }


    @Override
    public String updateUserFullName(String username, String updatedUserFullName) {

        User particularUser = getParticularUser(username);

        particularUser.setFullName(updatedUserFullName);
        User updatedUser = userRepository.save(particularUser);
        return "User full name updated to " + updatedUser.getFullName();
    }


    @Override
    public String updatePassword(String username, String updatedPassword) {

        User particularUser = getParticularUser(username);

        particularUser.setPassword(passwordEncoder.encode(updatedPassword));
        User updatedUser = userRepository.save(particularUser);
        return "Password updated successfully!";
    }


    private User getParticularUser(String username) {

        String tokenExtractedUsername = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        if(!tokenExtractedUsername.equals(username)){
            throw new AccessDeniedException("Access Denied!");
        }

        return userRepository
                .findByUsername(tokenExtractedUsername)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
