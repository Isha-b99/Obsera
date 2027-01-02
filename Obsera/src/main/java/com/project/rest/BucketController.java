package com.project.rest;

import com.project.dto.bucket.BucketResponse;
import com.project.serviceInterface.BucketServiceInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;

@RestController
@RequestMapping("/api/bucket")
public class BucketController {

    private final BucketServiceInterface bucketService;

    public BucketController(BucketServiceInterface bucketService) {
        this.bucketService = bucketService;
    }

    @PostMapping("/createBucket/{bucketName}")
    public ResponseEntity<BucketResponse> createBucket( @PathVariable String bucketName){
        BucketResponse createdBucket = bucketService.createBucket(bucketName);
        return new ResponseEntity<>(createdBucket, HttpStatus.CREATED);
    }

    @GetMapping("/retrieveBucket/{bucketId}")
    public ResponseEntity<BucketResponse> retrieveBucket( @PathVariable Long bucketId)
            throws AccessDeniedException {
        BucketResponse retrievedBucket = bucketService.retrieveBucket(bucketId);
        return new ResponseEntity<>(retrievedBucket, HttpStatus.OK);
    }

}
