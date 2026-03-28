package com.punit.fullstack.usermgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.punit.fullstack.usermgmt.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>{

    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
