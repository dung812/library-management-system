package com.library.services;

import com.library.domain.entities.Book;
import com.library.domain.enums.Genre;
import com.library.domain.exceptions.BookNotFoundException;
import com.library.repository.inmemory.InMemoryDatabase;

import java.util.List;
import java.util.stream.Collectors;

public class BookService {

    private final InMemoryDatabase db;

    public BookService(InMemoryDatabase db) {
        this.db = db;
    }

    /* ===================== CRUD ===================== */

    public void addBook(Book book) {
        db.addBook(book);
    }

    public Book getBookByIsbn(String isbn) {
        Book book = db.findBookByIsbn(isbn);
        if (book == null) {
            throw new BookNotFoundException("Book not found with ISBN: " + isbn);
        }
        return book;
    }

    public List<Book> getAllBooks() {
        return db.getBooks();
    }

    /* ===================== SEARCH ===================== */

    public List<Book> searchByTitle(String keyword) {
        return db.getBooks().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Book> searchByAuthor(String author) {
        return db.getBooks().stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Book> searchByGenre(Genre genre) {
        return db.getBooks().stream()
                .filter(b -> b.getGenre() == genre)
                .collect(Collectors.toList());
    }

    /* ===================== STATUS ===================== */

    public List<Book> getAvailableBooks() {
        return db.getBooks().stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    public List<Book> getBorrowedBooks() {
        return db.getBooks().stream()
                .filter(b -> !b.isAvailable())
                .collect(Collectors.toList());
    }
}
