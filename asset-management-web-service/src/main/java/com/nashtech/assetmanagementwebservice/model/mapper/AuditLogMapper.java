package com.nashtech.assetmanagementwebservice.model.mapper;

import com.nashtech.assetmanagementwebservice.entity.AuditLog;
import com.nashtech.assetmanagementwebservice.model.dto.AuditLogDTO;
import org.springframework.stereotype.Component;

@Component
public class AuditLogMapper {

	public static AuditLogDTO toDTO(AuditLog auditLog) {
		AuditLogDTO dto = new AuditLogDTO();
		dto.setId(auditLog.getId());
		dto.setEntityType(auditLog.getEntityType());
		dto.setEntityId(auditLog.getEntityId());
		dto.setAction(auditLog.getAction());
		dto.setPerformedBy(auditLog.getPerformedBy());
		dto.setTimestamp(auditLog.getTimestamp());
		dto.setOldValue(auditLog.getOldValue());
		dto.setNewValue(auditLog.getNewValue());
		dto.setDescription(auditLog.getDescription());
		return dto;
	}

	public static AuditLog toEntity(String entityType, Long entityId, String action,
									String performedBy, String oldValue, String newValue,
									String description) {
		AuditLog auditLog = new AuditLog();
		auditLog.setEntityType(entityType);
		auditLog.setEntityId(entityId);
		auditLog.setAction(action);
		auditLog.setPerformedBy(performedBy);
		auditLog.setOldValue(oldValue);
		auditLog.setNewValue(newValue);
		auditLog.setDescription(description);
		return auditLog;
	}

    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

}
