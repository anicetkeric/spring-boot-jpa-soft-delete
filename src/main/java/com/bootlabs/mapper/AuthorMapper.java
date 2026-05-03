package com.bootlabs.mapper;

import com.bootlabs.dto.request.AuthorRequest;
import com.bootlabs.dto.response.AuthorResponse;
import com.bootlabs.entities.Author;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AuthorMapper {

    // deletedAt is read from the entity automatically by name-matching
    AuthorResponse toResponse(Author author);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "books", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    Author toEntity(AuthorRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "books", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    void updateEntity(AuthorRequest request, @MappingTarget Author author);
}
