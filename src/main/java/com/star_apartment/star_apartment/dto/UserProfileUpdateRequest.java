package com.star_apartment.star_apartment.dto;

import jakarta.validation.constraints.NotBlank;

public record UserProfileUpdateRequest(
        @NotBlank String name,
        String phone
) { }
