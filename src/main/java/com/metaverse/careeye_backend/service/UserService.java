package com.metaverse.careeye_backend.service;

import com.metaverse.careeye_backend.domain.User;
import com.metaverse.careeye_backend.dto.UserLoginDto;
import com.metaverse.careeye_backend.dto.UserRegisterDto;
import com.metaverse.careeye_backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // ============================== 회원가입 ==============================

    public void register(UserRegisterDto dto) {

        if (userRepository.findByPassword(dto.getPassword()).isPresent()) {
            throw new IllegalStateException("이미 사용 중인 비밀번호입니다.");
        }

        User user = User.builder()
                .id(dto.getId())
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .email(dto.getEmail())
                .birth(dto.getBirth())
                .gender(dto.getGender())
                .phoneNumber(dto.getPhoneNumber())
                .build();

        userRepository.save(user);
    }

    // ============================== 로그인 ==============================

    public Map<String, Object> login(UserLoginDto dto) {

        User user = userRepository.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("아이디가 존재하지 않습니다."));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 틀렸습니다.");
        }

        Map<String, Object> result = new HashMap<>();
        result.put("status", "success");
        result.put("userId", user.getUserId());
        result.put("username", user.getUsername());

        return result;
    }
}
