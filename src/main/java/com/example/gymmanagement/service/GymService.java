package com.example.gymmanagement.service;

import com.example.gymmanagement.dto.gym.CreateGymDto;
import com.example.gymmanagement.dto.gym.ResponseGymDto;
import com.example.gymmanagement.entity.Gym;
import com.example.gymmanagement.mapper.GymMapper;
import com.example.gymmanagement.repository.GymRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GymService {

    private final GymRepository gymRepository;
    private final GymMapper gymMapper;

    @Transactional
    public void createGym(CreateGymDto createGymDto) {
        Gym gym = gymMapper.toEntity(createGymDto);
        if (gymRepository.existsByName(gym.getName())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Gym with name '" + createGymDto.name() + "' already exists"
            );        }
        gymRepository.save(gym);
    }

    @Transactional(readOnly = true)
    public List<ResponseGymDto> getAllGyms() {
        return gymRepository.findAll().stream()
                .map(gymMapper::toDto)
                .toList();
    }
}
