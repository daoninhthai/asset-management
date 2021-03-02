package com.nashtech.assetmanagementwebservice.service;

import com.nashtech.assetmanagementwebservice.model.dto.ActivityDTO;
import com.nashtech.assetmanagementwebservice.model.dto.ChartDataDTO;
import com.nashtech.assetmanagementwebservice.model.dto.DashboardStatsDTO;

import java.util.List;

public interface DashboardService {

    DashboardStatsDTO getStats();

    List<ChartDataDTO> getAssetsByCategory();

    List<ChartDataDTO> getAssetsByState();

    List<ChartDataDTO> getAssignmentsByMonth();

    List<ActivityDTO> getRecentActivities();

    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    }

}
