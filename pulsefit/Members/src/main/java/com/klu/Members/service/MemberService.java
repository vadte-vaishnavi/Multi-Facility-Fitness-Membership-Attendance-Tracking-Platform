package com.klu.Members.service;

import com.klu.Members.model.Member;
import com.klu.Members.repo.MemberRepository;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository repo;

    private final PasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public MemberService(MemberRepository repo) {
        this.repo = repo;
    }

    // CREATE MEMBER
    public Member create(Member member) {

        if (repo.existsByEmail(member.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already registered"
            );
        }

        member.setId(null);

        // Public registration always creates a MEMBER
        member.setRole("MEMBER");

        if (member.getPassword() == null ||
                member.getPassword().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Password is required"
            );
        }

        member.setPassword(
                encoder.encode(member.getPassword())
        );

        return repo.save(member);
    }

    // LOGIN
    public Member authenticate(String email, String password) {

        Member member = repo.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Invalid email or password"
                        )
                );

        if (password == null ||
                member.getPassword() == null ||
                !encoder.matches(password, member.getPassword())) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid email or password"
            );
        }

        return member;
    }

    // GET ALL MEMBERS
    public List<Member> getAll() {
        return repo.findAll();
    }

    // GET MEMBER BY ID
    public Member getById(Long id) {

        return repo.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Member not found: " + id
                        )
                );
    }

    // UPDATE MEMBER
    public Member update(Long id, Member updated) {

        Member existing = getById(id);

        repo.findByEmail(updated.getEmail())
                .ifPresent(member -> {

                    if (!member.getId().equals(id)) {
                        throw new ResponseStatusException(
                                HttpStatus.CONFLICT,
                                "Email already registered"
                        );
                    }
                });

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setHomeCenter(updated.getHomeCenter());
        existing.setStatus(updated.getStatus());

        // Password and role are not changed here.

        return repo.save(existing);
    }

    // DELETE MEMBER
    public void delete(Long id) {

        Member member = getById(id);

        repo.delete(member);
    }
}