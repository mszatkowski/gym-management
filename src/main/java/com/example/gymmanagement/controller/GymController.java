package com.example.gymmanagement.controller;

import com.example.gymmanagement.dto.gym.CreateGymDto;
import com.example.gymmanagement.dto.gym.ResponseGymDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gyms")
public class GymController {

    @PostMapping
    public ResponseEntity<Void> createGym(@Valid @RequestBody CreateGymDto createGymDto) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<ResponseGymDto>> getAllGyms() {
        return ResponseEntity.ok(List.of());
    }
}
