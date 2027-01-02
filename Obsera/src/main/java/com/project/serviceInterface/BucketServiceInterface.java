package com.project.serviceInterface;

import com.project.dto.bucket.BucketResponse;
import org.springframework.stereotype.Service;

@Service
public interface BucketServiceInterface {
    BucketResponse createBucket(Long userId, String bucketName);
}
