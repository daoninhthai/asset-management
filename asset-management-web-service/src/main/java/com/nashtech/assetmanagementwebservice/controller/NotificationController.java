package com.nashtech.assetmanagementwebservice.controller;

import com.nashtech.assetmanagementwebservice.model.dto.NotificationDTO;
import com.nashtech.assetmanagementwebservice.service.NotificationService;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class NotificationController {

    private final NotificationService notificationService;
    private static final Logger logger = LoggerFactory.getLogger(NotificationController.class);

    @Autowired
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @ApiOperation(value = "Get Notifications By User Id", response = NotificationDTO.class, responseContainer = "List")
    @GetMapping(value = "/notifications", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<NotificationDTO>> getNotifications(@RequestParam("userId") Long userId) {
        logger.info("Execute getNotifications() inside NotificationController");
        List<NotificationDTO> notifications = notificationService.getByUserId(userId);
        logger.info("Executed successful!");
        return ResponseEntity.ok(notifications);
    }

    @ApiOperation(value = "Get Unread Notification Count By User Id")
    @GetMapping(value = "/notifications/unread-count", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, Integer>> getUnreadCount(@RequestParam("userId") Long userId) {
        logger.info("Execute getUnreadCount() inside NotificationController");
        int count = notificationService.getUnreadCount(userId);
        Map<String, Integer> response = new HashMap<>();
        response.put("unreadCount", count);
        logger.info("Executed successful!");
        return ResponseEntity.ok(response);
    }

    @ApiOperation(value = "Mark A Notification As Read", response = NotificationDTO.class)
    @PutMapping(value = "/notifications/{id}/read", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<NotificationDTO> markAsRead(@PathVariable Long id) {
        logger.info("Execute markAsRead() inside NotificationController");
        NotificationDTO notification = notificationService.markAsRead(id);
        logger.info("Executed successful!");
        return ResponseEntity.ok(notification);
    }

    @ApiOperation(value = "Mark All Notifications As Read For A User")
    @PutMapping(value = "/notifications/read-all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> markAllAsRead(@RequestParam("userId") Long userId) {
        logger.info("Execute markAllAsRead() inside NotificationController");
        notificationService.markAllAsRead(userId);
        logger.info("Executed successful!");
        return ResponseEntity.ok().build();
    }
}
