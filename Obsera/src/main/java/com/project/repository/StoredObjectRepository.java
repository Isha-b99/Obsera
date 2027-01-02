package com.project.repository;

import com.project.entity.StoredObject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StoredObjectRepository extends JpaRepository<StoredObject, Long> {

    Optional<StoredObject> findByObjectName(String objectName);
    boolean existsByObjectNameAndBucket_BucketId(String objectName, Long bucketId);
}
