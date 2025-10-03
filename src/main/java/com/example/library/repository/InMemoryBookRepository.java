package com.example.library.repository;

import com.example.library.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryBookRepository implements BookRepository {
    private final Map<String, Book> bookConcurrentHashMap = new ConcurrentHashMap<>();

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(bookConcurrentHashMap.values());
    }

    @Override
    public Optional<Book> findById(String id) {
        return Optional.ofNullable(bookConcurrentHashMap.get(id));
    }

    @Override
    public Book save(Book book) {
        bookConcurrentHashMap.put(book.getId(), book);
        return book;
    }
}
