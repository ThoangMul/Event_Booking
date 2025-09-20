package com.example.MOCKsProject.repository;

import com.example.MOCKsProject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
