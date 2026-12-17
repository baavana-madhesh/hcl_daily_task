package com.hcl.books_api.dto;

import java.math.BigDecimal;

public record BookResponse(Long id, String title, String author, BigDecimal price, String isbn) {}
