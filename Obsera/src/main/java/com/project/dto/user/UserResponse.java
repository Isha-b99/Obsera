package com.project.dto.user;

import com.project.entity.Bucket;

import java.time.LocalDateTime;
import java.util.List;

public class UserResponse {

    private final Long id;
    private final String username;
    private final String userEmail;
    private final String role;
    private final String fullName;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private List<Bucket> buckets;

    public UserResponse(Long id, String username, String userEmail, String role, String fullName,
                        LocalDateTime createdAt, LocalDateTime updatedAt, List<Bucket> buckets) {
        this.id = id;
        this.username = username;
        this.userEmail = userEmail;
        this.role = role;
        this.fullName = fullName;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.buckets = buckets;
    }

    public UserResponse(Long id, String username, String userEmail, String role, String fullName,
                        LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.username = username;
        this.userEmail = userEmail;
        this.role = role;
        this.fullName = fullName;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getRole() {
        return role;
    }

    public String getFullName() {
        return fullName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public List<Bucket> getBuckets() {
        return buckets;
    }
}
