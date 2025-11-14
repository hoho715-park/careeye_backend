package com.metaverse.careeye_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UserRegisterDto {

    private String id;
    private String username;
    private String password;
    private String email;
    private String birth;
    private String gender;
    private String phoneNumber;
}
