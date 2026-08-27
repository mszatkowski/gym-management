package com.example.gymmanagement.repository;

import com.example.gymmanagement.dto.RevenueReportDto;
import com.example.gymmanagement.entity.MembershipStatus;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class RevenueReportDao {

    private final EntityManager entityManager;

    public List<RevenueReportDto> generateRevenueReport() {
        String jpql = """
                SELECT new com.example.gymmanagement.dto.RevenueReportDto(
                    g.name, SUM(mp.price), mp.currency
                )
                FROM Member m
                JOIN m.membershipPlan mp
                JOIN mp.gym g
                WHERE m.membershipStatus = :status
                GROUP BY g.name, mp.currency
                """;
        return entityManager.createQuery(jpql, RevenueReportDto.class)
                .setParameter("status", MembershipStatus.ACTIVE)
                .getResultList();
    }
}
