package com.example.entitygraph.service;

import com.example.entitygraph.dto.BookDto;
import com.example.entitygraph.service.impl.BookServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext
class BookServiceTest {

    @Autowired
    private BookServiceImpl bookServiceImpl;

    @Test
    void testLazyLoadingNPlusOneProblem() {
        System.out.println("\n========================================");
        System.out.println("TESTING LAZY LOADING (N+1 PROBLEM)");
        System.out.println("========================================");

        List<BookDto> books = bookServiceImpl.getBooksWithLazyLoading();
        int queryCount = bookServiceImpl.getLastQueryCount();

        System.out.println("Books fetched: " + books.size());
        System.out.println("Total queries executed: " + queryCount);
        System.out.println("Expected: 11 queries (1 for books + 10 for authors)");

        assertEquals(10, books.size());
        assertEquals(11, queryCount);

        // Verify that each book has authors
        books.forEach(book -> {
            assertNotNull(book.getAuthors());
            assertFalse(book.getAuthors().isEmpty());
            System.out.println("Book: " + book.getTitle() + " has " + book.getAuthors().size() + " authors");
        });
    }

    @Test
    void testEntityGraphOptimization() {
        System.out.println("\n========================================");
        System.out.println("TESTING ENTITY GRAPH (OPTIMIZED)");
        System.out.println("========================================");

        List<BookDto> books = bookServiceImpl.getBooksWithEntityGraph();
        int queryCount = bookServiceImpl.getLastQueryCount();

        System.out.println("Books fetched: " + books.size());
        System.out.println("Total queries executed: " + queryCount);
        System.out.println("Expected: 1 query (books with authors in single join)");

        assertEquals(10, books.size());
        assertEquals(1, queryCount, "Should execute only 1 query with EntityGraph");

        // Verify that each book has authors
        books.forEach(book -> {
            assertNotNull(book.getAuthors());
            assertFalse(book.getAuthors().isEmpty());
            System.out.println("Book: " + book.getTitle() + " has " + book.getAuthors().size() + " authors");
        });
    }

    @Test
    void compareQueryCounts() {
        System.out.println("\n========================================");
        System.out.println("QUERY COUNT COMPARISON");
        System.out.println("========================================");

        // Test lazy loading
        List<BookDto> lazyBooks = bookServiceImpl.getBooksWithLazyLoading();
        int lazyQueries = bookServiceImpl.getLastQueryCount();

        // Test entity graph
        List<BookDto> entityGraphBooks = bookServiceImpl.getBooksWithEntityGraph();
        int entityGraphQueries = bookServiceImpl.getLastQueryCount();

        System.out.println("\nLAZY LOADING RESULTS:");
        System.out.println("- Books fetched: " + lazyBooks.size());
        System.out.println("- Queries executed: " + lazyQueries);

        System.out.println("\nENTITY GRAPH RESULTS:");
        System.out.println("- Books fetched: " + entityGraphBooks.size());
        System.out.println("- Queries executed: " + entityGraphQueries);

        System.out.println("\nCOMPARISON:");
        System.out.println("- Query reduction: " + (lazyQueries - entityGraphQueries) + " fewer queries");
        System.out.println("- Performance improvement: " +
            String.format("%.2f%%", ((double)(lazyQueries - entityGraphQueries) / lazyQueries) * 100));

        // Assertions
        assertEquals(lazyBooks.size(), entityGraphBooks.size());
        assertTrue(entityGraphQueries < lazyQueries, "EntityGraph should use fewer queries");
        assertEquals(1, entityGraphQueries, "EntityGraph should use exactly 1 query");
    }
}
