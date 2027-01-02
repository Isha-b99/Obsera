package com.project.repository;

import com.project.entity.Bucket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BucketRepository extends JpaRepository<Bucket, Long> {

    Optional<Bucket> findByBucketName(String bucketName);
    boolean existsByBucketNameAndUser_UserId(String bucketName, Long userId);
}
