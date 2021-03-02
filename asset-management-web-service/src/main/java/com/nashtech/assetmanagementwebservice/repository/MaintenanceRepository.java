package com.nashtech.assetmanagementwebservice.repository;

import com.nashtech.assetmanagementwebservice.entity.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
@Transactional
public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    List<Maintenance> findByAssetId(int assetId);

    List<Maintenance> findByStatus(String status);

    List<Maintenance> findByScheduledDateBetween(LocalDate startDate, LocalDate endDate);
}
