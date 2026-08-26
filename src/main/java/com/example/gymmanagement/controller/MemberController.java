package com.example.gymmanagement.controller;

import com.example.gymmanagement.dto.member.CreateMemberDto;
import com.example.gymmanagement.dto.member.ResponseMemberDto;
import com.example.gymmanagement.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<Void> createMember(@Valid @RequestBody CreateMemberDto createMemberDto) {
        memberService.createMember(createMemberDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<ResponseMemberDto>> getAllMembers() {
        List<ResponseMemberDto> members = memberService.getAllMembers();
        return ResponseEntity.ok(members);
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> cancelMembership(@PathVariable Long memberId) {
        memberService.cancelMembership(memberId);
        return ResponseEntity.noContent().build();
    }
}
