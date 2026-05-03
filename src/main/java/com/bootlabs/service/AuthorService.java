package com.bootlabs.service;

import com.bootlabs.dto.request.AuthorRequest;
import com.bootlabs.dto.response.AuthorResponse;

import java.util.List;

public interface AuthorService {

    AuthorResponse create(AuthorRequest request);

    AuthorResponse update(Long id, AuthorRequest request);

    AuthorResponse getOne(Long id);

    List<AuthorResponse> getAll();

    void delete(Long id);
}
