package com.example.gymmanagement.controller;

import com.example.gymmanagement.dto.plan.CreateMembershipPlanDto;
import com.example.gymmanagement.dto.plan.ResponseMembershipPlanDto;
import com.example.gymmanagement.service.MembershipPlanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gyms/{gymId}/plans")
@RequiredArgsConstructor
public class MembershipPlanController {

    private final MembershipPlanService membershipPlanService;

    @PostMapping
    public ResponseEntity<Void> createMembershipPlan(
            @PathVariable Long gymId,
            @Valid @RequestBody CreateMembershipPlanDto createMembershipPlanDto) {
        membershipPlanService.createMembershipPlan(createMembershipPlanDto, gymId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<ResponseMembershipPlanDto>> getAllMembershipPlansForGym(@PathVariable Long gymId) {
        List<ResponseMembershipPlanDto> plans = membershipPlanService.getAllMembershipPlansForGym(gymId);
        return ResponseEntity.ok(plans);
    }
}
