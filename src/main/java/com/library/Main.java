package com.library;

import com.library.domain.entities.Book;
import com.library.domain.entities.Member;
import com.library.repository.inmemory.InMemoryDatabase;
import com.library.repository.inmemory.SeedData;
import com.library.services.BookService;
import com.library.services.MemberService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        InMemoryDatabase db = new InMemoryDatabase();
        SeedData.load(db);

        BookService bookService = new BookService(db);
        MemberService memberService = new MemberService(db);

        System.out.println("=== ALL BOOKS ===");
        bookService.getAllBooks().forEach(b -> {
            System.out.println(b.getTitle());
        });

        System.out.println("\n=== SEARCH: author contains 'martin' ===");
        bookService.searchByAuthor("martin")
                .forEach(b -> System.out.println(b.getTitle()));

        System.out.println("\n=== ALL MEMBERS ===");
        memberService.getAllMembers()
                .forEach(m -> System.out.println(m.getName()));

    }
}