package com.example.gymmanagement.service;

import com.example.gymmanagement.dto.member.CreateMemberDto;
import com.example.gymmanagement.dto.member.ResponseMemberDto;
import com.example.gymmanagement.entity.Member;
import com.example.gymmanagement.entity.MembershipPlan;
import com.example.gymmanagement.entity.MembershipStatus;
import com.example.gymmanagement.mapper.MemberMapper;
import com.example.gymmanagement.repository.MemberRepository;
import com.example.gymmanagement.repository.MembershipPlanRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final MembershipPlanRepository membershipPlanRepository;
    private final MemberMapper memberMapper;

    @Transactional
    public void createMember(CreateMemberDto dto) {

        MembershipPlan plan = membershipPlanRepository.findById(dto.membershipPlanId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Membership plan with ID " + dto.membershipPlanId() + " not found"
                ));

        long activeMemberCount = memberRepository.countByMembershipPlanIdAndMembershipStatus(
                plan.getId(), MembershipStatus.ACTIVE
        );

        if (activeMemberCount >= plan.getMaxMembers()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot register member: Membership plan limit reached."
            );
        }

        Member member = memberMapper.toEntity(dto);
        member.setMembershipPlan(plan);

        memberRepository.save(member);
    }

    @Transactional(readOnly = true)
    public List<ResponseMemberDto> getAllMembers() {
        return memberRepository.findAll().stream()
                .map(memberMapper::toDto)
                .toList();
    }

    @Transactional
    public void cancelMembership(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new EntityNotFoundException("Member with ID " + memberId + " not found"));

        member.setMembershipStatus(MembershipStatus.CANCELLED);
        memberRepository.save(member);
    }
}
