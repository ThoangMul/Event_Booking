package com.example.MOCKsProject.repository;

import com.example.MOCKsProject.entity.main.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
