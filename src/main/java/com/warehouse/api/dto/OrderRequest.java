package com.warehouse.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

public record OrderRequest(

        @NotNull
        LocalDate orderDate,

        @NotNull
        @Min(1)
        @Max(10)
        Integer priorityLevel,

        @NotNull
        @Positive
        Long customerId,

        @NotEmpty
        List<@NotNull @Valid Item> items

) {
    public record Item(

            @NotNull
            @Positive
            Long productId,

            @NotNull
            @Positive
            Integer quantity

    ) {
    }
}
