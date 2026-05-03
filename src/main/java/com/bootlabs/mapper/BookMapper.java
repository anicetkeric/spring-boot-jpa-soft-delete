package com.bootlabs.mapper;

import com.bootlabs.dto.request.BookRequest;
import com.bootlabs.dto.response.BookResponse;
import com.bootlabs.entities.Author;
import com.bootlabs.entities.Book;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {AuthorMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BookMapper {

    // deletedAt is read from the entity automatically by name-matching
    BookResponse toResponse(Book book);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", source = "authorId", qualifiedByName = "authorFromId")
    @Mapping(target = "deletedAt", ignore = true)
    Book toEntity(BookRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", source = "authorId", qualifiedByName = "authorFromId")
    @Mapping(target = "deletedAt", ignore = true)
    void updateEntity(BookRequest request, @MappingTarget Book book);

    @Named("authorFromId")
    default Author authorFromId(Integer id) {
        if (id == null) return null;
        Author author = new Author();
        author.setId(id);
        return author;
    }
}
