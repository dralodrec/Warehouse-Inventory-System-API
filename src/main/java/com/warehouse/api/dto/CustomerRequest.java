package com.warehouse.api.dto;

import jakarta.validation.constraints.*;

public record CustomerRequest(

        @NotBlank
        String name,

        @NotBlank
        @Email
        String email

) {
}
