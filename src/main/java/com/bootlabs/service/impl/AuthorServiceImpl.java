package com.bootlabs.service.impl;

import com.bootlabs.dto.request.AuthorRequest;
import com.bootlabs.dto.response.AuthorResponse;
import com.bootlabs.entities.Author;
import com.bootlabs.exception.ResourceNotFoundException;
import com.bootlabs.mapper.AuthorMapper;
import com.bootlabs.repositories.AuthorRepository;
import com.bootlabs.repositories.BookRepository;
import com.bootlabs.service.AuthorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository repository;
    private final BookRepository bookRepository;
    private final AuthorMapper mapper;

    public AuthorServiceImpl(AuthorRepository repository, BookRepository bookRepository, AuthorMapper mapper) {
        this.repository = repository;
        this.bookRepository = bookRepository;
        this.mapper = mapper;
    }

    @Override
    public AuthorResponse create(AuthorRequest request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }

    @Override
    public AuthorResponse update(Long id, AuthorRequest request) {
        Author author = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author", id));
        mapper.updateEntity(request, author);
        return mapper.toResponse(repository.saveAndFlush(author));
    }

    @Override
    public AuthorResponse getOne(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Author", id));
    }

    @Override
    public List<AuthorResponse> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        Author author = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author", id));

        // 1. Cascade to relationships FIRST
        bookRepository.softDeleteByAuthor(author, LocalDateTime.now());

        // 2. Then delete parent
        repository.delete(author);
    }
}
