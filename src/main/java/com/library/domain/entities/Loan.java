package com.library.domain.entities;

import com.library.domain.enums.LoanStatus;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {

    private String loanId;
    private String memberId;
    private String isbn;

    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    private LoanStatus status;
    private int finePaid;

    public Loan(String loanId, String memberId, String isbn,
                LocalDate borrowDate, LocalDate dueDate) {

        this.loanId = loanId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.status = LoanStatus.ACTIVE;
        this.finePaid = 0;
    }

    public boolean isReturned() {
        return status == LoanStatus.RETURNED;
    }

    public boolean isOverdue(LocalDate today) {
        LocalDate compareDate = (returnDate != null) ? returnDate : today;
        return compareDate.isAfter(dueDate);
    }

    public int calculateFine(LocalDate today, int dailyFine) {
        if (!isOverdue(today)) {
            return 0;
        }

        LocalDate compareDate = (returnDate != null) ? returnDate : today;
        long overdueDays = ChronoUnit.DAYS.between(dueDate, compareDate);
        return (int) overdueDays * dailyFine;
    }

    public void markReturned(LocalDate returnDate, int finePaid) {
        this.returnDate = returnDate;
        this.finePaid = finePaid;
        this.status = LoanStatus.RETURNED;
    }

    // Getters
    public String getLoanId() { return loanId; }
    public String getMemberId() { return memberId; }
    public String getIsbn() { return isbn; }
    public LoanStatus getStatus() { return status; }
    public int getFinePaid() { return finePaid; }
}
