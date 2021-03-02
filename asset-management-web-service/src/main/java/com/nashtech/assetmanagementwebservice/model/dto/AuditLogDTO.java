package com.nashtech.assetmanagementwebservice.model.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuditLogDTO {

	private Long id;

	private String entityType;

	private Long entityId;

	private String action;

	private String performedBy;

	private LocalDateTime timestamp;

	private String oldValue;

	private String newValue;

	private String description;
}
