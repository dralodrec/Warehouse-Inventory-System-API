package com.warehouse.api.dto;

import jakarta.validation.constraints.*;

public record ProductRequest(

        @NotBlank
        String name,

        @NotNull
        @PositiveOrZero
        Double price,

        @NotNull
        @PositiveOrZero
        Integer stock

) {
}
