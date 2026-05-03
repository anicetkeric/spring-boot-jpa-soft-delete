package com.bootlabs.controller;

import com.bootlabs.dto.request.AuthorRequest;
import com.bootlabs.dto.response.AuthorResponse;
import com.bootlabs.service.AuthorService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService entityService;

    public AuthorController(AuthorService entityService) {
        this.entityService = entityService;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> createAuthor(@RequestBody @Valid AuthorRequest request) {
        log.debug("REST request to save Author : {}", request);
        return new ResponseEntity<>(entityService.create(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponse> updateAuthor(@PathVariable Long id,
                                                        @Valid @RequestBody AuthorRequest request) {
        log.debug("REST request to update Author : {}", id);
        return ResponseEntity.ok(entityService.update(id, request));
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponse>> getAllAuthor() {
        log.debug("REST request to get all authors");
        return ResponseEntity.ok(entityService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getOneAuthor(@PathVariable Long id) {
        log.debug("REST request to get Author : {}", id);
        return ResponseEntity.ok(entityService.getOne(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        log.debug("REST request to delete Author : {}", id);
        entityService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
