package com.campus.CampusTechHub.dto;


import com.campus.CampusTechHub.entity.Role;

public record UserRequest(
        String name,
        String email,
        String passwordHash,
        Role role
) {

}
