package com.example.gymmanagement.mapper;

import com.example.gymmanagement.dto.member.CreateMemberDto;
import com.example.gymmanagement.dto.member.ResponseMemberDto;
import com.example.gymmanagement.entity.Member;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MemberMapper {

    Member toEntity(CreateMemberDto dto);

    ResponseMemberDto toDto(Member entity);
}
