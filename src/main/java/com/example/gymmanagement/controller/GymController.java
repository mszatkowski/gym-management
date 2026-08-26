package com.example.gymmanagement.controller;

import com.example.gymmanagement.dto.gym.CreateGymDto;
import com.example.gymmanagement.dto.gym.ResponseGymDto;
import com.example.gymmanagement.service.GymService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gyms")
@RequiredArgsConstructor
public class GymController {

    private final GymService gymService;

    @PostMapping
    public ResponseEntity<Void> createGym(@Valid @RequestBody CreateGymDto createGymDto) {
        gymService.createGym(createGymDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<ResponseGymDto>> getAllGyms() {
        List<ResponseGymDto> gyms = gymService.getAllGyms();
        return ResponseEntity.ok(gyms);
    }
}
