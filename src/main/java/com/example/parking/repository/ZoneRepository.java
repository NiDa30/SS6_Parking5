package com.example.parking.repository;

import com.example.parking.dto.ZoneStatisticsResponse;
import com.example.parking.entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ZoneRepository extends JpaRepository<Zone, Long> {

    @Query("SELECT new com.example.parking.dto.ZoneStatisticsResponse(z.id, z.name, z.capacity, z.occupiedSpots, (z.capacity - z.occupiedSpots)) " +
           "FROM Zone z")
    List<ZoneStatisticsResponse> findAllZoneStatistics();
}
