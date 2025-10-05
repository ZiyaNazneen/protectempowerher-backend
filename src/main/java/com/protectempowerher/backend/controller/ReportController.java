package com.protectempowerher.controller;

import com.protectempowerher.dto.ReportRequest;
import com.protectempowerher.entity.Report;
import com.protectempowerher.service.ReportService;
import com.protectempowerher.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;
    private final JwtUtil jwtUtil;

    private String extractEmailFromToken(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            return jwtUtil.extractEmail(token);
        }
        return null;
    }

    @PostMapping
    public Report createReport(@RequestBody ReportRequest request, 
                               @RequestHeader(value = "Authorization", required = false) String authHeader) {
        String userEmail = extractEmailFromToken(authHeader);
        return reportService.createReport(request, userEmail);
    }

    @GetMapping
    public List<Report> getAllReports() {
        return reportService.getAllReports();
    }

    @GetMapping("/{id}")
    public Report getReportById(@PathVariable Long id) {
        return reportService.getReportById(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteReport(@PathVariable Long id) {
        reportService.deleteReport(id);
        return "Report deleted successfully";
    }
}
