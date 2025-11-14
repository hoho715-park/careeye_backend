package com.metaverse.careeye_backend.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Senior {

    @Id
    @Column(name = "senior_id")
    private String seniorId;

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
    @JsonIgnore   // ★ 직렬화 문제 해결 핵심
    private User user;
}
