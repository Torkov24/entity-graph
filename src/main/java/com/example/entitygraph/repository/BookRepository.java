package com.example.entitygraph.repository;

import com.example.entitygraph.entity.Book;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Method with EntityGraph - will fetch authors in single query
    @EntityGraph(attributePaths = "authors")
    @Query("SELECT b FROM Book b")
    List<Book> findAllWithAuthors();
}
