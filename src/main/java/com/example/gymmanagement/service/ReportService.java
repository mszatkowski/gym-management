package com.example.gymmanagement.service;

import com.example.gymmanagement.dto.RevenueReportDto;
import com.example.gymmanagement.repository.RevenueReportDao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final RevenueReportDao revenueReportDao;

    public List<RevenueReportDto> generateRevenueReport() {
        return revenueReportDao.generateRevenueReport();
    }
}
