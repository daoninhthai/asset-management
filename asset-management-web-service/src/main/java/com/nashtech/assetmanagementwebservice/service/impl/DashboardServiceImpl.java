package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.entity.AuditLog;
import com.nashtech.assetmanagementwebservice.model.dto.ActivityDTO;
import com.nashtech.assetmanagementwebservice.model.dto.ChartDataDTO;
import com.nashtech.assetmanagementwebservice.model.dto.DashboardStatsDTO;
import com.nashtech.assetmanagementwebservice.repository.AssetRepository;
import com.nashtech.assetmanagementwebservice.repository.AuditLogRepository;
import com.nashtech.assetmanagementwebservice.repository.DepartmentRepository;
import com.nashtech.assetmanagementwebservice.service.DashboardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DashboardServiceImpl implements DashboardService {

    private final AssetRepository assetRepository;
    private final DepartmentRepository departmentRepository;
    private final AuditLogRepository auditLogRepository;
    private static final Logger logger = LoggerFactory.getLogger(DashboardServiceImpl.class);

    private static final List<String> CHART_COLORS = Arrays.asList(
            "#FF6384", "#36A2EB", "#FFCE56", "#4BC0C0", "#9966FF",
            "#FF9F40", "#FF6384", "#C9CBCF", "#7BC225", "#E74C3C"
    );

    @Autowired
    public DashboardServiceImpl(AssetRepository assetRepository,
                                DepartmentRepository departmentRepository,
                                AuditLogRepository auditLogRepository) {
        this.assetRepository = assetRepository;
        this.departmentRepository = departmentRepository;
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    public DashboardStatsDTO getStats() {
        logger.info("Attempting to get dashboard stats...");
        DashboardStatsDTO stats = new DashboardStatsDTO();
        stats.setTotalAssets(assetRepository.count());
        stats.setTotalDepartments(departmentRepository.count());

        List<Object[]> reportData = assetRepository.getDataForReport();
        long totalAssigned = 0;
        for (Object[] record : reportData) {
            Number assigned = (Number) record[2];
            if (assigned != null) {
                totalAssigned += assigned.longValue();
            }
        }
        stats.setActiveAssignments(totalAssigned);
        logger.info("Successfully got dashboard stats!");
        return stats;
    }

    @Override
    public List<ChartDataDTO> getAssetsByCategory() {
        logger.info("Attempting to get assets by category...");
        List<Object[]> reportData = assetRepository.getDataForReport();
        List<ChartDataDTO> chartData = new ArrayList<>();
        int colorIndex = 0;
        for (Object[] record : reportData) {
            String category = String.valueOf(record[0]);
            Number total = (Number) record[1];
            String color = CHART_COLORS.get(colorIndex % CHART_COLORS.size());
            chartData.add(new ChartDataDTO(category, total != null ? total.longValue() : 0L, color));
            colorIndex++;
        }
        logger.info("Successfully got assets by category!");
        return chartData;
    }

    @Override
    public List<ChartDataDTO> getAssetsByState() {
        logger.info("Attempting to get assets by state...");
        List<Object[]> reportData = assetRepository.getDataForReport();
        long available = 0, notAvailable = 0, assigned = 0, waitingRecycling = 0, recycled = 0;
        for (Object[] record : reportData) {
            Number av = (Number) record[3];
            Number na = (Number) record[4];
            Number wr = (Number) record[5];
            Number rc = (Number) record[6];
            Number as = (Number) record[2];
            if (av != null) available += av.longValue();
            if (na != null) notAvailable += na.longValue();
            if (wr != null) waitingRecycling += wr.longValue();
            if (rc != null) recycled += rc.longValue();
            if (as != null) assigned += as.longValue();
        }
        List<ChartDataDTO> chartData = new ArrayList<>();
        chartData.add(new ChartDataDTO("Available", available, "#4BC0C0"));
        chartData.add(new ChartDataDTO("Not Available", notAvailable, "#FF6384"));
        chartData.add(new ChartDataDTO("Assigned", assigned, "#36A2EB"));
        chartData.add(new ChartDataDTO("Waiting for Recycling", waitingRecycling, "#FFCE56"));
        chartData.add(new ChartDataDTO("Recycled", recycled, "#9966FF"));
        logger.info("Successfully got assets by state!");
        return chartData;
    }

    @Override
    public List<ChartDataDTO> getAssignmentsByMonth() {
        logger.info("Attempting to get assignments by month...");
        List<ChartDataDTO> chartData = new ArrayList<>();
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun",
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        for (int i = 0; i < months.length; i++) {
            chartData.add(new ChartDataDTO(months[i], 0L, CHART_COLORS.get(i % CHART_COLORS.size())));
        }
        logger.info("Successfully got assignments by month!");
        return chartData;
    }

    @Override
    public List<ActivityDTO> getRecentActivities() {
        logger.info("Attempting to get recent activities...");
        List<AuditLog> recentLogs = auditLogRepository
                .findAllByOrderByTimestampDesc(PageRequest.of(0, 10))
                .getContent();
        List<ActivityDTO> activities = recentLogs.stream()
                .map(log -> {
                    ActivityDTO activity = new ActivityDTO();
                    activity.setId(log.getId());
                    activity.setType(log.getAction());
                    activity.setDescription(log.getDescription() != null ? log.getDescription() :
                            log.getAction() + " " + log.getEntityType() + " #" + log.getEntityId());
                    activity.setPerformer(log.getPerformedBy());
                    activity.setTimestamp(log.getTimestamp());
                    return activity;
                })
                .collect(Collectors.toList());
        logger.info("Successfully got " + activities.size() + " recent activities!");
        return activities;
    }
}
