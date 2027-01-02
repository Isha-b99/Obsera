package com.project.repository;

import com.project.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    // custom finder method
    Optional<User> findByUsername(String userName);
    boolean existsByUsernameAndUserIdNot(String username, Long userId);
    boolean existsByUserEmailAndUserIdNot(String userEmail, Long userId);
    boolean existsByUsername(String username);
    boolean existsByUserEmail(String userEmail);
}
