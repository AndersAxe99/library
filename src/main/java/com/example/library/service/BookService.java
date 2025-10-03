package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks(Optional<Integer> fromYear, Optional<Integer> toYear) {
        return bookRepository.findAll().stream()
                .filter(book -> fromYear.map(from -> book.getYear() >= from).orElse(true))
                .filter(book -> toYear.map(to -> book.getYear() <= to).orElse(true))
                .sorted(Comparator.comparing(Book::getTitle))
                .collect(Collectors.toList());
    }

    public Optional<Book> getBookById(String id) {
        return bookRepository.findById(id);
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    //Endast för att populera böcker för testsyfte
    @PostConstruct
    public void preloadBooks() {
        bookRepository.save(new Book("1", "Pippi Långstrump", "Astrid Lindgren", 1945, List.of("Barn")));
        bookRepository.save(new Book("2", "Harry Potter och den flammande bägaren", "JK Rowling", 2000, List.of("Barn", "Fantasy")));
        bookRepository.save(new Book("3", "Harry Potter och de vises sten", "JK Rowling",1997, List.of("Barn", "Fantasy")));
        bookRepository.save(new Book("4", "Harry Potter och fången från Azkaban", "JK Rowling", 2001, List.of("Barn", "Fantasy")));
    }
}
