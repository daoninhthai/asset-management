package com.nashtech.assetmanagementwebservice.controller;

import com.nashtech.assetmanagementwebservice.model.dto.ActivityDTO;
import com.nashtech.assetmanagementwebservice.model.dto.ChartDataDTO;
import com.nashtech.assetmanagementwebservice.model.dto.DashboardStatsDTO;
import com.nashtech.assetmanagementwebservice.service.DashboardService;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class DashboardController {

    private final DashboardService dashboardService;
    private static final Logger logger = LoggerFactory.getLogger(DashboardController.class);

    @Autowired
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @ApiOperation(value = "Get Dashboard Statistics", response = DashboardStatsDTO.class)
    @GetMapping(value = "/dashboard/stats", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DashboardStatsDTO> getStats() {
        logger.info("Execute getStats() inside DashboardController");
        DashboardStatsDTO stats = dashboardService.getStats();
        logger.info("Executed successful!");
        return ResponseEntity.ok(stats);
    }

    @ApiOperation(value = "Get Assets By Category Chart Data", response = ChartDataDTO.class, responseContainer = "List")
    @GetMapping(value = "/dashboard/assets-by-category", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ChartDataDTO>> getAssetsByCategory() {
        logger.info("Execute getAssetsByCategory() inside DashboardController");
        List<ChartDataDTO> chartData = dashboardService.getAssetsByCategory();
        logger.info("Executed successful!");
        return ResponseEntity.ok(chartData);
    }

    @ApiOperation(value = "Get Assets By State Chart Data", response = ChartDataDTO.class, responseContainer = "List")
    @GetMapping(value = "/dashboard/assets-by-state", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ChartDataDTO>> getAssetsByState() {
        logger.info("Execute getAssetsByState() inside DashboardController");
        List<ChartDataDTO> chartData = dashboardService.getAssetsByState();
        logger.info("Executed successful!");
        return ResponseEntity.ok(chartData);
    }

    @ApiOperation(value = "Get Assignments By Month Chart Data", response = ChartDataDTO.class, responseContainer = "List")
    @GetMapping(value = "/dashboard/assignments-by-month", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ChartDataDTO>> getAssignmentsByMonth() {
        logger.info("Execute getAssignmentsByMonth() inside DashboardController");
        List<ChartDataDTO> chartData = dashboardService.getAssignmentsByMonth();
        logger.info("Executed successful!");
        return ResponseEntity.ok(chartData);
    }

    @ApiOperation(value = "Get Recent Activities", response = ActivityDTO.class, responseContainer = "List")
    @GetMapping(value = "/dashboard/recent-activities", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ActivityDTO>> getRecentActivities() {
        logger.info("Execute getRecentActivities() inside DashboardController");
        List<ActivityDTO> activities = dashboardService.getRecentActivities();
        logger.info("Executed successful!");
        return ResponseEntity.ok(activities);
    }
}
