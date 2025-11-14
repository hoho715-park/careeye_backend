package com.metaverse.careeye_backend.repository;

import com.metaverse.careeye_backend.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findById(String id);   // 🔥 로그인용

    Optional<User> findByUsername(String username);

    Optional<User> findByPassword(String password);
}
