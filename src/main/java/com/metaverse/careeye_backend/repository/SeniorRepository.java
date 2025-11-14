package com.metaverse.careeye_backend.repository;

import com.metaverse.careeye_backend.domain.Senior;
import com.metaverse.careeye_backend.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeniorRepository extends JpaRepository<Senior, String> {

    // user로 조회해야 JPA가 user_id를 자동 비교
    List<Senior> findByUser(User user);
}
