package com.metaverse.careeye_backend.controller;

import com.metaverse.careeye_backend.dto.UserLoginDto;
import com.metaverse.careeye_backend.dto.UserRegisterDto;
import com.metaverse.careeye_backend.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody UserRegisterDto dto) {
        userService.register(dto);
        return "회원가입 성공";
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody UserLoginDto dto) {

        return userService.login(dto);
    }
}
