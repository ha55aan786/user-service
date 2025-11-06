package com.micro.discovery.user_service.repository;

import com.micro.discovery.user_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

