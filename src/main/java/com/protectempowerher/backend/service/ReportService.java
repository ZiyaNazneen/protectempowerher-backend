package com.protectempowerher.service;

import com.protectempowerher.dto.ReportRequest;
import com.protectempowerher.entity.Report;
import com.protectempowerher.entity.User;
import com.protectempowerher.repository.ReportRepository;
import com.protectempowerher.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    private final ReportRepository reportRepository;
    private final UserRepository userRepository;

    public ReportService(ReportRepository reportRepository, UserRepository userRepository) {
        this.reportRepository = reportRepository;
        this.userRepository = userRepository;
    }

    public Report createReport(ReportRequest request, String userEmail) {
        User user = null;
        if (userEmail != null) {
            user = userRepository.findByEmail(userEmail).orElse(null);
        }

        Report report = Report.builder()
                .incidentType(request.getIncidentType())
                .description(request.getDescription())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .ipfsCid(request.getIpfsCid())
                .reportHash(request.getReportHash())
                .blockchainTx(request.getBlockchainTx())
                .timestamp(LocalDateTime.now())
                .user(user)
                .build();

        return reportRepository.save(report);
    }

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    public Report getReportById(Long id) {
        return reportRepository.findById(id).orElseThrow(() -> new RuntimeException("Report not found"));
    }

    public void deleteReport(Long id) {
        reportRepository.deleteById(id);
    }
}
