package com.metaverse.careeye_backend.controller;

import com.metaverse.careeye_backend.domain.Senior;
import com.metaverse.careeye_backend.dto.SeniorRegisterDto;
import com.metaverse.careeye_backend.service.SeniorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/senior")
@RequiredArgsConstructor
public class SeniorController {

    private final SeniorService seniorService;

    // 등록
    @PostMapping("/register")
    public String register(@RequestBody SeniorRegisterDto dto) {
        seniorService.register(dto);
        return "Senior registered successfully!";
    }

    // ⭐ 조회 API 추가
    @GetMapping("/list/{userId}")
    public List<Senior> getSeniorList(@PathVariable Long userId) {
        return seniorService.getSeniorList(userId);
    }
}
