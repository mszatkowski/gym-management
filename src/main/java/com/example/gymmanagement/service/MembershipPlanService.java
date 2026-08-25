package com.example.gymmanagement.service;

import com.example.gymmanagement.dto.plan.CreateMembershipPlanDto;
import com.example.gymmanagement.dto.plan.ResponseMembershipPlanDto;
import com.example.gymmanagement.entity.Gym;
import com.example.gymmanagement.entity.MembershipPlan;
import com.example.gymmanagement.mapper.MembershipPlanMapper;
import com.example.gymmanagement.repository.GymRepository;
import com.example.gymmanagement.repository.MembershipPlanRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MembershipPlanService {

    private final MembershipPlanRepository membershipPlanRepository;
    private final GymRepository gymRepository;
    private final MembershipPlanMapper membershipPlanMapper;

    @Transactional
    public void createMembershipPlan(CreateMembershipPlanDto createMembershipPlanDto, Long gymId) {
        Gym gym = gymRepository.findById(gymId)
                .orElseThrow(() -> new EntityNotFoundException("Gym with id " + gymId + " not found"));

        MembershipPlan membershipPlan = membershipPlanMapper.toEntity(createMembershipPlanDto);
        membershipPlan.setGym(gym);

        membershipPlanRepository.save(membershipPlan);
    }

    @Transactional(readOnly = true)
    public List<ResponseMembershipPlanDto> getAllMembershipPlansForGym(Long gymId) {
        return membershipPlanRepository.findByGymId(gymId).stream()
                .map(membershipPlanMapper::toDto)
                .toList();
    }
}
