package com.example.entitygraph.service;

import com.example.entitygraph.dto.BookDto;

import java.util.List;

/**
 * BookService
 * <p>
 * Service interface for managing books and their authors.
 */
public interface BookService {

    /**
     * Fetch books with authors using lazy loading (may cause N+1 problem)
     */
    List<BookDto> getBooksWithLazyLoading();

    /**
     * Fetch books with authors using EntityGraph to avoid N+1 problem
     */
    List<BookDto> getBooksWithEntityGraph();
}
