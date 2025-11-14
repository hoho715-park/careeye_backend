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

    /* =====================================
        🔵 1. 시니어 등록
    ===================================== */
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

    /* =====================================
        🔵 2. 시니어 전체 조회 (사용자 기반)
    ===================================== */
    public List<Senior> getSeniorList(Long userId) {
        return seniorRepository.findByUserUserId(userId);
    }

    /* =====================================
        🟡 3. 시니어 삭제
    ===================================== */
    public void deleteSenior(String seniorId) {
        if (!seniorRepository.existsById(seniorId)) {
            throw new IllegalArgumentException("존재하지 않는 시니어 ID입니다.");
        }
        seniorRepository.deleteById(seniorId);
    }

    /* =====================================
        🟢 4. 시니어 수정
    ===================================== */
    public Senior updateSenior(String seniorId, Senior updated) {

        Senior senior = seniorRepository.findById(seniorId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 시니어 ID입니다."));

        // 값 업데이트
        senior.setSeniorName(updated.getSeniorName());
        senior.setHospitalId(updated.getHospitalId());
        senior.setRoomNumber(updated.getRoomNumber());
        senior.setSeniorBirth(updated.getSeniorBirth());
        senior.setSeniorGender(updated.getSeniorGender());
        senior.setSpecialNote(updated.getSpecialNote());

        return seniorRepository.save(senior);
    }
}
