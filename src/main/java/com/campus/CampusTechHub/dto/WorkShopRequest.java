package com.campus.CampusTechHub.dto;

import com.campus.CampusTechHub.entity.WorkShopStatus;
import jakarta.validation.constraints.*;

import java.time.Instant;

public record WorkShopRequest(

        @NotBlank(message = "El titulo es obligatorio")
        @Size(max = 150, message = "El titulo no puede superar los 150 caracteres")
        String title,

        @NotBlank(message = "La descripcion es obligatoria")
        @Size(max = 250, message = "La descripcion no debe superar los 250 caracteres")
        String description,

        @NotBlank(message = "El nombre del mentor es obligatoria")
        @Size(max = 100, message = "El nombre no debe superar los 100 de caracteres")
        String mentorName,

        @NotBlank(message = "La categoria es obligatoria")
        @Size(max = 100, message = "La categoria no debe superar los 100 caracteres")
        String category,

        @NotNull(message = "La fecha y hora son obligatorias")
        @Future(message = "La fecha y hora deben ser futuras")
        Instant scheduledAt,

        @Positive(message = "La capacidad max debe ser mayor que cero")
        int maxCapacity,

        @NotNull(message = "El estado es obligatorio")
        WorkShopStatus status
) {
}
