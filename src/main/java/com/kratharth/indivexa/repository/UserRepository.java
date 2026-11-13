package com.kratharth.indivexa.repository;

import com.kratharth.indivexa.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    List<User> findAllByOrderByRatingDesc();

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}