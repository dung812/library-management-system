package com.library.repository.inmemory;

import com.library.domain.entities.Book;
import com.library.domain.entities.Loan;
import com.library.domain.entities.Member;

import java.util.*;

public class InMemoryDatabase {

    /*
    *   List → report, filter, thống kê
    *   Map → O(1) lookup ISBN / MemberId
    *   Set → validate email/phone unique
    *   Không để logic nghiệp vụ ở đây → single responsibility
    * */
    // Core storage
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private final List<Loan> loans = new ArrayList<>();

    // Fast lookup
    private final Map<String, Book> bookByIsbn = new HashMap<>();
    private final Map<String, Member> memberById = new HashMap<>();

    // Unique validation
    private final Set<String> usedEmails = new HashSet<>();
    private final Set<String> usedPhones = new HashSet<>();

    /* ===================== BOOK ===================== */

    public void addBook(Book book) {
        books.add(book);
        bookByIsbn.put(book.getIsbn(), book);
    }

    public Book findBookByIsbn(String isbn) {
        return bookByIsbn.get(isbn);
    }

    public List<Book> getBooks() {
        return books;
    }

    /* ===================== MEMBER ===================== */

    public void addMember(Member member) {
        members.add(member);
        memberById.put(member.getId(), member);
        usedEmails.add(member.getEmail());
        usedPhones.add(member.getPhone());
    }

    public Member findMemberById(String id) {
        return memberById.get(id);
    }

    public boolean isEmailUsed(String email) {
        return usedEmails.contains(email);
    }

    public boolean isPhoneUsed(String phone) {
        return usedPhones.contains(phone);
    }

    public List<Member> getMembers() {
        return members;
    }

    /* ===================== LOAN ===================== */

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public List<Loan> getLoans() {
        return loans;
    }
}
