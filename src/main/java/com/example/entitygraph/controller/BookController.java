package com.example.entitygraph.controller;

import com.example.entitygraph.dto.BookDto;
import com.example.entitygraph.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Slf4j
public class BookController {

    private final BookService bookService;

    @GetMapping("/lazy")
    public ResponseEntity<List<BookDto>> getBooksWithLazyLoading() {
        log.info("Testing lazy loading approach");
        List<BookDto> books = bookService.getBooksWithLazyLoading();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/entity-graph")
    public ResponseEntity<List<BookDto>> getBooksWithEntityGraph() {
        log.info("Testing entity graph approach");
        List<BookDto> books = bookService.getBooksWithEntityGraph();
        return ResponseEntity.ok(books);
    }
}
