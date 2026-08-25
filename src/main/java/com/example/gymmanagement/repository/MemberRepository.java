package com.example.gymmanagement.repository;

import com.example.gymmanagement.entity.Member;
import com.example.gymmanagement.entity.MembershipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

    long countByMembershipPlanIdAndMembershipStatus(Long planId, MembershipStatus status);
}
