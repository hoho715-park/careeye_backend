package com.metaverse.careeye_backend.repository;

import com.metaverse.careeye_backend.domain.Senior;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeniorRepository extends JpaRepository<Senior, String> {

    // user.userId 기준 시니어 찾기
    List<Senior> findByUserUserId(Long userId);

    // 필요하면 이름 검색도 가능
    List<Senior> findBySeniorName(String seniorName);
}
