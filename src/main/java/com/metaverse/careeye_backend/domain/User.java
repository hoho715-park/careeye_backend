package com.metaverse.careeye_backend.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;  // PK, auto increment

    @Column(nullable = true)
    private String id; // 중복 가능 닉네임 등

    @Column(nullable = true)
    private String username; // 중복 가능

    @Column(nullable = false, unique = true)
    private String password; // 비밀번호 중복 불가

    @Column(nullable = true)
    private String email;

    @Column(nullable = true)
    private String birth;  // yyyy-MM-dd

    @Column(nullable = true)
    private String gender;

    @Column(nullable = true, name = "phone_number")
    private String phoneNumber;
}
