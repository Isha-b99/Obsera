package com.project.serviceInterface;

import com.project.dto.bucket.BucketResponse;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;

@Service
public interface BucketServiceInterface {
    BucketResponse createBucket(String bucketName);
    BucketResponse retrieveBucket(Long bucketId) throws AccessDeniedException;
}
