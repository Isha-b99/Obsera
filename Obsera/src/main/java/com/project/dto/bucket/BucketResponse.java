package com.project.dto.bucket;

import java.time.LocalDateTime;

public class BucketResponse {

    private final Long bucketId;
    private final String bucketName;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public BucketResponse(Long bucketId, String bucketName, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.bucketId = bucketId;
        this.bucketName = bucketName;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getBucketId() {
        return bucketId;
    }

    public String getBucketName() {
        return bucketName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
