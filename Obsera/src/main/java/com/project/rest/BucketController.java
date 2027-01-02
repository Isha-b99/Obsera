package com.project.rest;

import com.project.dto.bucket.BucketResponse;
import com.project.serviceInterface.BucketServiceInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bucket")
public class BucketController {

    private final BucketServiceInterface bucketService;

    public BucketController(BucketServiceInterface bucketService) {
        this.bucketService = bucketService;
    }

    @PostMapping("/createBucket/{userId}/{bucketName}")
    public ResponseEntity<BucketResponse> createBucket(@PathVariable Long userId,
                                                       @PathVariable String bucketName){
        BucketResponse createdBucket = bucketService.createBucket(userId, bucketName);
        return new ResponseEntity<>(createdBucket, HttpStatus.CREATED);
    }

}
