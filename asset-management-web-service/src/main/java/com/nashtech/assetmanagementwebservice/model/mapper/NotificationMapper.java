package com.nashtech.assetmanagementwebservice.model.mapper;

import com.nashtech.assetmanagementwebservice.entity.Notification;
import com.nashtech.assetmanagementwebservice.model.dto.NotificationDTO;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

	public static NotificationDTO toDTO(Notification notification) {
		NotificationDTO dto = new NotificationDTO();
		dto.setId(notification.getId());
		dto.setUserId(notification.getUserId());
		dto.setTitle(notification.getTitle());
		dto.setMessage(notification.getMessage());
		dto.setType(notification.getType());
		dto.setRead(notification.isRead());
		dto.setCreatedDate(notification.getCreatedDate());
		return dto;
	}

	public static Notification toEntity(Long userId, String title, String message, String type) {
		Notification notification = new Notification();
		notification.setUserId(userId);
		notification.setTitle(title);
		notification.setMessage(message);
		notification.setType(type);
		notification.setRead(false);
		return notification;
	}
}
