package com.metaverse.careeye_backend.service;

import com.metaverse.careeye_backend.domain.Senior;
import com.metaverse.careeye_backend.domain.User;
import com.metaverse.careeye_backend.dto.SeniorRegisterDto;
import com.metaverse.careeye_backend.repository.SeniorRepository;
import com.metaverse.careeye_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeniorService {

    private final SeniorRepository seniorRepository;
    private final UserRepository userRepository;

    // ⭐ 시니어 등록
    public void register(SeniorRegisterDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("유효한 사용자 ID가 아닙니다."));

        Senior senior = Senior.builder()
                .seniorId(dto.getSeniorId())
                .hospitalId(dto.getHospitalId())
                .roomNumber(dto.getRoom())
                .seniorName(dto.getName())
                .seniorBirth(LocalDate.parse(dto.getBirthDate()))
                .seniorGender(dto.getGender())
                .specialNote(dto.getNotes())
                .user(user)
                .build();

        seniorRepository.save(senior);
    }

    // ⭐ 사용자별 시니어 전체 조회
    public List<Senior> getSeniorList(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        return seniorRepository.findByUser(user);
    }
}
