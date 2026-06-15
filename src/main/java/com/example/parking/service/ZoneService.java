package com.example.parking.service;

import com.example.parking.dto.ZoneStatisticsResponse;
import com.example.parking.entity.Zone;
import com.example.parking.repository.ZoneRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ZoneService {

    private final ZoneRepository zoneRepository;

    // Cách 1: Xử lý logic tại Service
    public List<ZoneStatisticsResponse> getZoneStatsV1() {
        long startTime = System.currentTimeMillis();
        
        List<Zone> zones = zoneRepository.findAll();
        List<ZoneStatisticsResponse> stats = zones.stream().map(zone -> ZoneStatisticsResponse.builder()
                .id(zone.getId())
                .name(zone.getName())
                .capacity(zone.getCapacity())
                .occupiedSpots(zone.getOccupiedSpots())
                .availableSpots(zone.getCapacity() - zone.getOccupiedSpots())
                .build())
                .collect(Collectors.toList());

        long endTime = System.currentTimeMillis();
        log.info("API v1 (Service Logic) execution time: {} ms", (endTime - startTime));
        return stats;
    }

    // Cách 2: Sử dụng JPQL Projection trực tiếp tại Repository
    public List<ZoneStatisticsResponse> getZoneStatsV2() {
        long startTime = System.currentTimeMillis();
        
        List<ZoneStatisticsResponse> stats = zoneRepository.findAllZoneStatistics();

        long endTime = System.currentTimeMillis();
        log.info("API v2 (JPQL Projection) execution time: {} ms", (endTime - startTime));
        return stats;
    }
}
