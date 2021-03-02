package com.nashtech.assetmanagementwebservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
public class ScheduledTaskConfig {
    // Enables Spring's scheduled task execution capability.
    // Scheduled tasks are defined in ScheduledTaskService.
}
