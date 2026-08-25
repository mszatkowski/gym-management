package com.example.gymmanagement.mapper;

import com.example.gymmanagement.dto.gym.CreateGymDto;
import com.example.gymmanagement.dto.gym.ResponseGymDto;
import com.example.gymmanagement.entity.Gym;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface GymMapper {

    Gym toEntity(CreateGymDto dto);

    ResponseGymDto toDto(Gym entity);
}
