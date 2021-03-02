package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.entity.Notification;
import com.nashtech.assetmanagementwebservice.exception.NotFoundException;
import com.nashtech.assetmanagementwebservice.model.dto.NotificationDTO;
import com.nashtech.assetmanagementwebservice.model.mapper.NotificationMapper;
import com.nashtech.assetmanagementwebservice.repository.NotificationRepository;
import com.nashtech.assetmanagementwebservice.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private static final Logger logger = LoggerFactory.getLogger(NotificationServiceImpl.class);

    @Autowired
    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public List<NotificationDTO> getByUserId(Long userId) {
        logger.info("Attempting to get notifications for user id " + userId + "...");
        List<Notification> notifications = notificationRepository.findByUserIdOrderByCreatedDateDesc(userId);
        logger.info("Successfully got " + notifications.size() + " notifications for user id " + userId + "!");
        return notifications.stream()
                .map(NotificationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public int getUnreadCount(Long userId) {
        logger.info("Attempting to get unread count for user id " + userId + "...");
        int count = notificationRepository.countByUserIdAndIsReadFalse(userId);
        logger.info("User id " + userId + " has " + count + " unread notifications!");
        return count;
    }

    @Override
    public NotificationDTO markAsRead(Long id) {
        logger.info("Attempting to mark notification id " + id + " as read...");
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Notification not found with id: " + id));
        notification.setRead(true);
        notification = notificationRepository.save(notification);
        logger.info("Successfully marked notification id " + id + " as read!");
        return NotificationMapper.toDTO(notification);
    }

    @Override
    public void markAllAsRead(Long userId) {
        logger.info("Attempting to mark all notifications as read for user id " + userId + "...");
        notificationRepository.markAllAsReadByUserId(userId);
        logger.info("Successfully marked all notifications as read for user id " + userId + "!");
    }

    @Override
    public NotificationDTO create(Long userId, String title, String message, String type) {
        logger.info("Attempting to create notification for user id " + userId + "...");
        Notification notification = NotificationMapper.toEntity(userId, title, message, type);
        notification = notificationRepository.save(notification);
        logger.info("Successfully created notification with id=" + notification.getId() + " for user id " + userId + "!");
        return NotificationMapper.toDTO(notification);
    }
}
