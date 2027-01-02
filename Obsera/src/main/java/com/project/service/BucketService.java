package com.project.service;

import com.project.dto.bucket.BucketResponse;
import com.project.entity.Bucket;
import com.project.entity.User;
import com.project.repository.BucketRepository;
import com.project.repository.UserRepository;
import com.project.serviceInterface.BucketServiceInterface;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BucketService implements BucketServiceInterface {

    private final UserRepository userRepository;
    private final BucketRepository bucketRepository;

    public BucketService(UserRepository userRepository, BucketRepository bucketRepository) {
        this.userRepository = userRepository;
        this.bucketRepository = bucketRepository;
    }

    @Override
    public BucketResponse createBucket(Long userId, String bucketName) {

        Optional<User> userOptional = userRepository.findById(userId);
        if(userOptional.isPresent()){
            if(bucketRepository.existsByBucketNameAndUser_UserId(bucketName, userId)){
                throw new RuntimeException("Bucket already exists");
            }
            User particularUser = userOptional.get();
            Bucket bucket = new Bucket();
            bucket.setUser(particularUser);
            bucket.setBucketName(bucketName);
            Bucket savedBucket = bucketRepository.save(bucket);
            return new BucketResponse(savedBucket.getBucketId(), savedBucket.getBucketName(),
                    savedBucket.getCreatedAt(), savedBucket.getUpdatedAt());
        }
        else{
            throw new RuntimeException("User doesn't exist.");
        }
    }
}
