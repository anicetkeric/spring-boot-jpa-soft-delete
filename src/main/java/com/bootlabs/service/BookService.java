package com.bootlabs.service;

import com.bootlabs.dto.request.BookRequest;
import com.bootlabs.dto.response.BookResponse;

import java.util.List;

public interface BookService {

    BookResponse create(BookRequest request);

    BookResponse update(Long id, BookRequest request);

    BookResponse getOne(Long id);

    List<BookResponse> getAll();

    void delete(Long id);
}
