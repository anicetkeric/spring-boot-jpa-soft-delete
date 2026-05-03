package com.bootlabs.entities;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Base class providing soft-delete capability via a {@code deleted_at} timestamp column.
 * Entities that extend this class are never physically removed; instead, Hibernate
 * intercepts DELETE and issues UPDATE … SET deleted_at = now().
 */
@Getter
@Setter
@MappedSuperclass
public abstract class SoftDeletable implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;
}
