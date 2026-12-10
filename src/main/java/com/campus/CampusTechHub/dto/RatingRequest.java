package com.campus.CampusTechHub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RatingRequest(

        @NotBlank
        @NotNull
        @Size(min = 1, max = 5, message = "el comentario no debe superar los 5 caracteres")
        Integer score,

        @NotBlank
        @Size(max = 200, message = "el comentario no debe superar los 200 caracteres")
        String comment
) {
}
