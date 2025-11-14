package com.metaverse.careeye_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UserLoginDto {
    private String id;           // 로그인용 ID
    private String password;     // 비밀번호
}
