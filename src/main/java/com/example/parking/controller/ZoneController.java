package com.example.parking.controller;

import com.example.parking.dto.ApiResponse;
import com.example.parking.dto.ZoneStatisticsResponse;
import com.example.parking.service.ZoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ZoneController {

    private final ZoneService zoneService;

    @GetMapping("/v1/zones/stats")
    public ResponseEntity<ApiResponse<List<ZoneStatisticsResponse>>> getStatsV1() {
        List<ZoneStatisticsResponse> stats = zoneService.getZoneStatsV1();
        return ResponseEntity.ok(ApiResponse.<List<ZoneStatisticsResponse>>builder()
                .success(true)
                .message("Fetch zone statistics v1 (Service Logic) successful")
                .data(stats)
                .build());
    }

    @GetMapping("/v2/zones/stats")
    public ResponseEntity<ApiResponse<List<ZoneStatisticsResponse>>> getStatsV2() {
        List<ZoneStatisticsResponse> stats = zoneService.getZoneStatsV2();
        return ResponseEntity.ok(ApiResponse.<List<ZoneStatisticsResponse>>builder()
                .success(true)
                .message("Fetch zone statistics v2 (JPQL Projection) successful")
                .data(stats)
                .build());
    }
}
