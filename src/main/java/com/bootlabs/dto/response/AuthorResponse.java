package com.bootlabs.dto.response;

import java.time.LocalDateTime;

public record AuthorResponse(Integer id, String lastname, String firstname, LocalDateTime deletedAt) {}
