package com.library.domain.entities;

import com.library.domain.enums.Role;

import java.time.LocalDate;

public class Member extends Person {

    private LocalDate registerDate;

    public Member(String id, String name, String email, String phone, LocalDate registerDate) {
        super(id, name, email, phone);
        this.registerDate = registerDate;
    }

    @Override
    public Role getRole() {
        return Role.MEMBER;
    }

    public LocalDate getRegisterDate() {
        return registerDate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Register Date: " + registerDate);
    }
}
