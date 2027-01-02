package com.project.service;

import com.project.dto.bucket.BucketResponse;
import com.project.entity.Bucket;
import com.project.entity.User;
import com.project.repository.BucketRepository;
import com.project.repository.UserRepository;
import com.project.serviceInterface.BucketServiceInterface;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;

@Service
public class BucketService implements BucketServiceInterface {

    private final UserRepository userRepository;
    private final BucketRepository bucketRepository;

    public BucketService(UserRepository userRepository, BucketRepository bucketRepository) {
        this.userRepository = userRepository;
        this.bucketRepository = bucketRepository;
    }

    @Override
    public BucketResponse createBucket(String bucketName) {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

            if(bucketRepository.existsByBucketNameAndUser_UserId(bucketName, user.getUserId())){
                throw new RuntimeException("Bucket already exists");
            }
            Bucket bucket = new Bucket();
            bucket.setUser(user);
            bucket.setBucketName(bucketName);
            Bucket savedBucket = bucketRepository.save(bucket);
            return new BucketResponse(savedBucket.getBucketId(), savedBucket.getBucketName(),
                    savedBucket.getCreatedAt(), savedBucket.getUpdatedAt());
    }


    @Override
    public BucketResponse retrieveBucket(Long bucketId) throws AccessDeniedException {
        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Bucket retrievedBucket = bucketRepository
                .findById(bucketId)
                .orElseThrow(() -> new RuntimeException("Bucket not found"));

        if (!retrievedBucket.getUser().getUserId().equals(user.getUserId())) {
            throw new AccessDeniedException("Access denied");
        }

        return new BucketResponse(retrievedBucket.getBucketId(), retrievedBucket.getBucketName(),
                retrievedBucket.getCreatedAt(), retrievedBucket.getUpdatedAt());
    }


}
