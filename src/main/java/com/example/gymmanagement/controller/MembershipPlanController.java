package com.example.gymmanagement.controller;

import com.example.gymmanagement.dto.plan.CreateMembershipPlanDto;
import com.example.gymmanagement.dto.plan.ResponseMembershipPlanDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gyms/{gymId}/plans")
public class MembershipPlanController {

    @PostMapping
    public ResponseEntity<Void> createMembershipPlan(
            @PathVariable Long gymId,
            @Valid @RequestBody CreateMembershipPlanDto createMembershipPlanDto) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<ResponseMembershipPlanDto>> getAllMembershipPlansForGym(@PathVariable Long gymId) {
        return ResponseEntity.ok(List.of());
    }
}
