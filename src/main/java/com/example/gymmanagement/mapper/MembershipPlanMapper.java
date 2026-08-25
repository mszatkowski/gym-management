package com.example.gymmanagement.mapper;

import com.example.gymmanagement.dto.plan.CreateMembershipPlanDto;
import com.example.gymmanagement.dto.plan.ResponseMembershipPlanDto;
import com.example.gymmanagement.entity.MembershipPlan;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MembershipPlanMapper {

    MembershipPlan toEntity(CreateMembershipPlanDto dto);

    ResponseMembershipPlanDto toDto(MembershipPlan entity);
}
