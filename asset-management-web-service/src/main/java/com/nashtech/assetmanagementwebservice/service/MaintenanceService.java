package com.nashtech.assetmanagementwebservice.service;

import com.nashtech.assetmanagementwebservice.model.dto.MaintenanceDTO;
import com.nashtech.assetmanagementwebservice.model.request.CreateMaintenanceRequest;
import com.nashtech.assetmanagementwebservice.model.request.UpdateMaintenanceRequest;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceService {

    List<MaintenanceDTO> getAll();

    MaintenanceDTO getById(Long id);

    List<MaintenanceDTO> getByAssetId(int assetId);

    List<MaintenanceDTO> getByStatus(String status);

    List<MaintenanceDTO> getByScheduledDateBetween(LocalDate startDate, LocalDate endDate);

    MaintenanceDTO create(CreateMaintenanceRequest request);

    MaintenanceDTO update(Long id, UpdateMaintenanceRequest request);

    void delete(Long id);

    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

}
