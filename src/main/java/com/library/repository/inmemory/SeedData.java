package com.library.repository.inmemory;

import com.library.domain.entities.Book;
import com.library.domain.entities.Member;
import com.library.domain.enums.Genre;

import java.time.LocalDate;

public class SeedData {

    public static void load(InMemoryDatabase db) {

        /* ===================== BOOKS ===================== */
        db.addBook(new Book(
                "9780132350884",
                "Clean Code",
                "Robert C. Martin",
                2008,
                Genre.TECHNOLOGY,
                3
        ));

        db.addBook(new Book(
                "9780201633610",
                "Design Patterns",
                "Erich Gamma",
                1994,
                Genre.TECHNOLOGY,
                2
        ));

        db.addBook(new Book(
                "9780134494166",
                "Effective Java",
                "Joshua Bloch",
                2018,
                Genre.TECHNOLOGY,
                4
        ));

        db.addBook(new Book(
                "9780061120084",
                "To Kill a Mockingbird",
                "Harper Lee",
                1960,
                Genre.FICTION,
                5
        ));

        /* ===================== MEMBERS ===================== */
        db.addMember(new Member(
                "M001",
                "Nguyen Van A",
                "a@gmail.com",
                "0909000001",
                LocalDate.now().minusDays(10)
        ));

        db.addMember(new Member(
                "M002",
                "Tran Thi B",
                "b@gmail.com",
                "0909000002",
                LocalDate.now().minusDays(5)
        ));

        db.addMember(new Member(
                "M003",
                "Le Van C",
                "c@gmail.com",
                "0909000003",
                LocalDate.now()
        ));
    }
}
