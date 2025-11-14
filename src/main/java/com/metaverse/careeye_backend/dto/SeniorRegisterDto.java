package com.metaverse.careeye_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SeniorRegisterDto {

    private String seniorId;
    private String hospitalId;
    private String room;
    private String name;
    private String birthDate;
    private String gender;
    private String notes;
    private Long userId;   // 프론트에서 보내야 함!
}
