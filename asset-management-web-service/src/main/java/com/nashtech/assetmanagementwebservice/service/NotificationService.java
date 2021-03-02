package com.nashtech.assetmanagementwebservice.service;

import com.nashtech.assetmanagementwebservice.model.dto.NotificationDTO;

import java.util.List;

public interface NotificationService {

    List<NotificationDTO> getByUserId(Long userId);

    int getUnreadCount(Long userId);

    NotificationDTO markAsRead(Long id);

    void markAllAsRead(Long userId);

    NotificationDTO create(Long userId, String title, String message, String type);
}
