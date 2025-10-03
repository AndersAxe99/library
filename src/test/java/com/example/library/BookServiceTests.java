package com.example.library;

import com.example.library.model.Book;
import com.example.library.repository.InMemoryBookRepository;
import com.example.library.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


class BookServiceTests {
    private BookService bookService;

    @BeforeEach
    void setUp() {
        bookService = new BookService(new InMemoryBookRepository());
    }

    @Test
    void getBookById() {
        Book book = new Book("1", "test titel", "test författare", 2025, List.of("Barn"));
        bookService.addBook(book);
        Optional<Book> bookById = bookService.getBookById("1");

        assertTrue(bookById.isPresent());
        assertEquals("test titel", bookById.get().getTitle());

    }

    @Test
    void findAllBooks() {
        Book testBook1 = new Book("1", "test titel", "test författare", 2025, List.of("Barn"));
        Book testBook2 = new Book("2", "test titel", "test författare", 2025, List.of("Barn"));
        Book testBook3 = new Book("3", "test titel", "test författare", 2025, List.of("Barn"));

        bookService.addBook(testBook1);
        bookService.addBook(testBook2);
        bookService.addBook(testBook3);

        List<Book> allBooks = bookService.getAllBooks(Optional.empty(), Optional.empty());

        assertEquals(3, allBooks.size());
    }

}
