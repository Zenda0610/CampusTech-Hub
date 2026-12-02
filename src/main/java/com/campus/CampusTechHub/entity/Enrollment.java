package com.campus.CampusTechHub.entity;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;


@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Entity
public class Enrollment {
    private Long id;
    private User user;
    private Workshop workshop;
    private Instant enrolledAt;



}
