package com.library.domain.entities;

import com.library.domain.enums.Genre;

public class Book extends Item {

    private String isbn;
    private String author;
    private int publishedYear;
    private Genre genre;
    private int quantity;
    private int borrowedCount;

    public Book(
            String isbn,
            String title,
            String author,
            int publishedYear,
            Genre genre,
            int quantity
    ) {
        super(isbn, title);
        this.isbn = isbn;
        this.author = author;
        this.publishedYear = publishedYear;
        this.genre = genre;
        this.quantity = quantity;
        this.borrowedCount = 0;
    }

    @Override
    public String getType() {
        return "BOOK";
    }

    public boolean isAvailable() {
        return quantity > 0;
    }

    public void increaseBorrowedCount() {
        borrowedCount++;
    }

    public void decreaseQuantity() {
        quantity--;
    }

    public void increaseQuantity() {
        quantity++;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("ISBN: " + isbn);
        System.out.println("Author: " + author);
        System.out.println("Year: " + publishedYear);
        System.out.println("Genre: " + genre);
        System.out.println("Quantity: " + quantity);
        System.out.println("Borrowed Count: " + borrowedCount);
    }

    // Getters
    public String getIsbn() { return isbn; }
    public String getAuthor() { return author; }
    public int getPublishedYear() { return publishedYear; }
    public Genre getGenre() { return genre; }
    public int getQuantity() { return quantity; }
    public int getBorrowedCount() { return borrowedCount; }
}
