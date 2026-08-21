package com.example.gymmanagement.controller;

import com.example.gymmanagement.dto.member.CreateMemberDto;
import com.example.gymmanagement.dto.member.ResponseMemberDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @PostMapping
    public ResponseEntity<Void> createMember(@Valid @RequestBody CreateMemberDto createMemberDto) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<ResponseMemberDto>> getAllMembers() {
        return ResponseEntity.ok(List.of());
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> cancelMembership(@PathVariable Long memberId) {
        return ResponseEntity.noContent().build();
    }
}
