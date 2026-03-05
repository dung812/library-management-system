package com.library.services;

import com.library.domain.entities.Member;
import com.library.domain.exceptions.InvalidInputException;
import com.library.domain.exceptions.MemberNotFoundException;
import com.library.repository.inmemory.InMemoryDatabase;

import java.util.List;

public class MemberService {

    private final InMemoryDatabase db;

    public MemberService(InMemoryDatabase db) {
        this.db = db;
    }

    /* ===================== REGISTER ===================== */

    public void registerMember(Member member) {

        if (db.isEmailUsed(member.getEmail())) {
            throw new InvalidInputException("Email already used: " + member.getEmail());
        }

        if (db.isPhoneUsed(member.getPhone())) {
            throw new InvalidInputException("Phone already used: " + member.getPhone());
        }

        db.addMember(member);
    }

    /* ===================== QUERY ===================== */

    public Member getMemberById(String memberId) {
        Member member = db.findMemberById(memberId);
        if (member == null) {
            throw new MemberNotFoundException("Member not found: " + memberId);
        }
        return member;
    }

    public List<Member> getAllMembers() {
        return db.getMembers();
    }
}
