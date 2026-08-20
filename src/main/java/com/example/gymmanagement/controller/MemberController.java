package com.example.gymmanagement.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")

public class MemberController {
    @PostMapping
    public void createMember() {
    }

    @GetMapping
    public void getAllMembers() {
    }

    @DeleteMapping("/{memberId}")
    public void cancelMembership(@PathVariable Long memberId) {
    }
}
