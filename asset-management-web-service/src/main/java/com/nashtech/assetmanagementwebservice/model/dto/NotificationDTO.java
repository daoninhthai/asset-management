package com.nashtech.assetmanagementwebservice.model.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NotificationDTO {

	private Long id;

	private Long userId;

	private String title;

	private String message;

	private String type;

	private boolean isRead;

	private LocalDateTime createdDate;
}
