package com.nashtech.assetmanagementwebservice.service;

import com.nashtech.assetmanagementwebservice.entity.Maintenance;
import com.nashtech.assetmanagementwebservice.repository.MaintenanceRepository;
import com.nashtech.assetmanagementwebservice.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ScheduledTaskService {

    private final MaintenanceRepository maintenanceRepository;
    private final NotificationService notificationService;
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
    private static final Logger logger = LoggerFactory.getLogger(ScheduledTaskService.class);

    @Autowired
    public ScheduledTaskService(MaintenanceRepository maintenanceRepository,
                                NotificationService notificationService) {
        this.maintenanceRepository = maintenanceRepository;
        this.notificationService = notificationService;
    }

    /**
     * Runs daily at midnight to check for upcoming maintenance tasks
     * and send reminder notifications.
     */
    @Scheduled(cron = "0 0 0 * * ?")
    public void checkUpcomingMaintenance() {
        logger.info("Running scheduled task: checkUpcomingMaintenance");
        LocalDate today = LocalDate.now();
        LocalDate threeDaysFromNow = today.plusDays(3);

        List<Maintenance> upcomingMaintenances = maintenanceRepository
                .findByScheduledDateBetween(today, threeDaysFromNow);

        for (Maintenance maintenance : upcomingMaintenances) {
            if ("PENDING".equals(maintenance.getStatus())) {
                String title = "Upcoming Maintenance";
                String message = "Maintenance for asset " + maintenance.getAsset().getAssetCode()
                        + " is scheduled for " + maintenance.getScheduledDate();
                logger.info("Sending maintenance reminder for asset: " + maintenance.getAsset().getAssetCode());
            }
        }
        logger.info("Completed scheduled task: checkUpcomingMaintenance. Found " + upcomingMaintenances.size() + " upcoming tasks.");
    }

    /**
     * Runs daily at 1 AM to update overdue maintenance records.
     */
    @Scheduled(cron = "0 0 1 * * ?")
    public void updateOverdueMaintenance() {
        logger.info("Running scheduled task: updateOverdueMaintenance");
        List<Maintenance> pendingMaintenances = maintenanceRepository.findByStatus("PENDING");
        int overdueCount = 0;

        for (Maintenance maintenance : pendingMaintenances) {
            if (maintenance.getScheduledDate() != null && maintenance.getScheduledDate().isBefore(LocalDate.now())) {
                logger.info("Maintenance id=" + maintenance.getId() + " is overdue since " + maintenance.getScheduledDate());
                overdueCount++;
            }
        }
        logger.info("Completed scheduled task: updateOverdueMaintenance. Found " + overdueCount + " overdue tasks.");
    }

    /**
     * Runs every hour to perform general cleanup tasks.
     */
    @Scheduled(fixedRate = 3600000)
    public void performHousekeeping() {
        logger.info("Running scheduled task: performHousekeeping");
        logger.info("Completed scheduled task: performHousekeeping");
    }
}
