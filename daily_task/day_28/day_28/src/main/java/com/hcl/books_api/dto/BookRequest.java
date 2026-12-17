package com.hcl.books_api.dto;

import com.hcl.books_api.validation.ValidIsbn;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;

public record BookRequest(
        @NotBlank(message = "Title is required")
        @Size(min = 2, max = 100, message = "Title must contain 2 to 100 characters")
        String title,

        @NotBlank(message = "Author is required")
        @Size(min = 2, max = 80, message = "Author must contain 2 to 80 characters")
        String author,

        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than zero")
        BigDecimal price,

        @NotBlank(message = "ISBN is required")
        @ValidIsbn
        String isbn
) {}
