
package com.hcl.books_api.dto;

public record BookResponse(
        Long id,
        String title,
        String author,
        double price
) {}