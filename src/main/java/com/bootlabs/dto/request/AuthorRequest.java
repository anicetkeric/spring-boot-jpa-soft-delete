package com.bootlabs.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(
        @NotBlank @Size(max = 100) String lastname,
        @Size(max = 255) String firstname
) {}
