package com.example.gymmanagement.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gyms/{gymId}/plans")
public class MembershipPlanController {

    @PostMapping
    public void createMembershipPlan(@PathVariable Long gymId) {
    }

    @GetMapping
    public void getAllMembershipPlansForGym(@PathVariable Long gymId) {
    }
}
