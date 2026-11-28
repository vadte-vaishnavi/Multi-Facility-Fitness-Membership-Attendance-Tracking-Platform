package com.klu.Members;

import com.klu.Members.model.*;
import com.klu.Members.service.*;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/members")
public class MembersController {

    private final MemberService service;
    private final JWTService jwtService;

    public MembersController(MemberService service, JWTService jwtService) {
        this.service = service;
        this.jwtService = jwtService;
    }

    // CREATE MEMBER
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Member create(@Valid @RequestBody Member member) {
        return service.create(member);
    }

    // GET ALL MEMBERS
    @GetMapping
    public List<Member> getAll() {
        return service.getAll();
    }

    // GET MEMBER BY ID
    @GetMapping("/{id}")
    public Member getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE MEMBER
    @PutMapping("/{id}")
    public Member update(
            @PathVariable Long id,
            @Valid @RequestBody Member member) {

        return service.update(id, member);
    }

    // DELETE MEMBER
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
    
    // LOGIN AND GENERATE JWT
    @PostMapping("/token")
    public Map<String, String> token(
            @RequestBody Map<String, String> body) {

        Member member = service.authenticate(
                body.get("email"),
                body.get("password")
        );

        String token = jwtService.generateJWT(
                Map.of("username", member.getEmail()),
                member.getRole(),
                member.getId().intValue()
        );

        return Map.of("token", token);
    }
}