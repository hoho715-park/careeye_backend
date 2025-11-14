package com.metaverse.careeye_backend.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Senior {

    @Id
    @Column(name = "senior_id")
    private String seniorId;  // PK 직접 입력

    @Column(name = "hospital_id")
    private String hospitalId;

    @Column(name = "room_number")
    private String roomNumber;

    @Column(name = "senior_name")
    private String seniorName;

    @Column(name = "senior_birth")
    private LocalDate seniorBirth;

    @Column(name = "senior_gender")
    private String seniorGender;

    @Column(name = "special_note")
    private String specialNote;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
}
