package com.bootlabs.controller;

import com.bootlabs.dto.request.BookRequest;
import com.bootlabs.dto.response.BookResponse;
import com.bootlabs.service.BookService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService entityService;

    public BookController(BookService entityService) {
        this.entityService = entityService;
    }

    @PostMapping
    public ResponseEntity<BookResponse> createBook(@RequestBody @Valid BookRequest request) {
        log.debug("REST request to save Book : {}", request);
        return new ResponseEntity<>(entityService.create(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(@PathVariable Long id,
                                                    @Valid @RequestBody BookRequest request) {
        log.debug("REST request to update Book : {}", id);
        return ResponseEntity.ok(entityService.update(id, request));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBook() {
        log.debug("REST request to get all books");
        return ResponseEntity.ok(entityService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getOneBook(@PathVariable Long id) {
        log.debug("REST request to get Book : {}", id);
        return ResponseEntity.ok(entityService.getOne(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        log.debug("REST request to delete Book : {}", id);
        entityService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
