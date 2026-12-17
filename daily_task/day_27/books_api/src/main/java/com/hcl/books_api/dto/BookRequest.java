
package com.hcl.books_api.dto;

public record BookRequest(
        String title,
        String author,
        double price
) {}