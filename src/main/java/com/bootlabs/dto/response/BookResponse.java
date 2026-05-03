package com.bootlabs.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BookResponse(
        Integer id,
        String title,
        String isbn,
        String description,
        Integer page,
        BigDecimal price,
        AuthorResponse author,
        LocalDateTime deletedAt
) {}
