package com.bootlabs.service.impl;

import com.bootlabs.dto.request.BookRequest;
import com.bootlabs.dto.response.BookResponse;
import com.bootlabs.entities.Book;
import com.bootlabs.exception.ResourceNotFoundException;
import com.bootlabs.mapper.BookMapper;
import com.bootlabs.repositories.BookRepository;
import com.bootlabs.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository repository;
    private final BookMapper mapper;

    public BookServiceImpl(BookRepository repository, BookMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public BookResponse create(BookRequest request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }

    @Override
    public BookResponse update(Long id, BookRequest request) {
        Book book = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
        mapper.updateEntity(request, book);
        return mapper.toResponse(repository.saveAndFlush(book));
    }

    @Override
    public BookResponse getOne(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
    }

    @Override
    public List<BookResponse> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        Book book = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));

        // Triggers @SQLDelete — issues UPDATE book SET deleted_at = NOW() WHERE id = ?
        // No actual DELETE statement is executed.
        repository.delete(book);
    }
}
