package com.campus.CampusTechHub.entity;


import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class WorkShop {
    private Long id;
    private String title;
    private String description;
    private String mentorName;
    private String category;
    private Instant scheduledAt;
    private int maxCapacity;
    private WorkShopStatus status;

    public WorkShop(
            String title,
            String description,
            String mentorName,
            String category,
            Instant scheduledAt,
            int maxCapacity
    ) {
        updateDetails(title, description, mentorName, category, scheduledAt, maxCapacity);
        this.status = WorkShopStatus.PROGRAMADO;
    }

    public void updateDetails(
            String title,
            String description,
            String mentorName,
            String category,
            Instant scheduledAt,
            int maxCapacity
    ) {
        this.title = title;
        this.description = description;
        this.mentorName = mentorName;
        this.category = category;
        this.scheduledAt = scheduledAt;
        this.maxCapacity = maxCapacity;
    }

    public void changeStatus(WorkShopStatus status) {
        this.status = status;
    }
}
