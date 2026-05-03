package com.bootlabs.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record BookRequest(
        @NotBlank @Size(max = 100) String title,
        String isbn,
        String description,
        Integer page,
        BigDecimal price,
        Integer authorId
) {}
