package com.example.entitygraph.service.impl;

import com.example.entitygraph.dto.AuthorDto;
import com.example.entitygraph.dto.BookDto;
import com.example.entitygraph.entity.Book;
import com.example.entitygraph.repository.BookRepository;
import com.example.entitygraph.service.BookService;
import com.example.entitygraph.util.QueryCounter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    private final QueryCounter queryCounter;

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> getBooksWithLazyLoading() {
        log.info("=== LAZY LOADING TEST - Starting ===");
        queryCounter.reset();

        // This will execute 1 query to fetch all books
        List<Book> books = bookRepository.findAll();
        log.info("Fetched {} books", books.size());

        // Now when we access authors for each book, it will trigger N additional queries
        List<BookDto> bookDtoList = books.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        int totalQueries = queryCounter.getCount();
        log.info("=== LAZY LOADING TEST - Completed with {} total queries ===", totalQueries);
        return bookDtoList;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> getBooksWithEntityGraph() {
        log.info("=== ENTITY GRAPH TEST - Starting ===");
        queryCounter.reset();

        // This will execute 1 query to fetch all books with their authors
        List<Book> books = bookRepository.findAllWithAuthors();
        log.info("Fetched {} books with authors using EntityGraph", books.size());

        // Authors are already loaded, no additional queries needed
        List<BookDto> bookDtoList = books.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        int totalQueries = queryCounter.getCount();
        log.info("=== ENTITY GRAPH TEST - Completed with {} total queries ===", totalQueries);
        return bookDtoList;
    }

    private BookDto convertToDto(Book book) {
        // when accessing authors, it will trigger lazy loading (book.getAuthors()) - If not already loaded
        List<AuthorDto> authorDtoList = book.getAuthors().stream()
                .map(author ->
                        new AuthorDto(
                                author.getId(),
                                author.getName(),
                                author.getEmail()
                        ))
                .collect(Collectors.toList());

        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                authorDtoList
        );
    }

    public int getLastQueryCount() {
        return queryCounter.getCount();
    }
}
