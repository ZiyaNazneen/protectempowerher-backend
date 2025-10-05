package com.protectempowerher.dto;

import lombok.Data;

@Data
public class ReportRequest {
    private String incidentType;
    private String description;
    private Double latitude;
    private Double longitude;
    private String ipfsCid;
    private String reportHash;
    private String blockchainTx;
}
