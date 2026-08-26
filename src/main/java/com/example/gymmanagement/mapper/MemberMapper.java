package com.example.gymmanagement.mapper;

import com.example.gymmanagement.dto.member.CreateMemberDto;
import com.example.gymmanagement.dto.member.ResponseMemberDto;
import com.example.gymmanagement.entity.Member;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MemberMapper {

    Member toEntity(CreateMemberDto dto);

    @Mapping(source = "membershipPlan.name", target = "membershipPlanName")
    @Mapping(source = "membershipPlan.gym.name", target = "gymName")
    ResponseMemberDto toDto(Member entity);
}
