package com.nashtech.assetmanagementwebservice.service;

import com.nashtech.assetmanagementwebservice.model.dto.AuditLogDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AuditLogService {

    void log(String entityType, Long entityId, String action,
             String performedBy, String oldValue, String newValue,
             String description);

    List<AuditLogDTO> getByEntity(String entityType, Long entityId);

    Page<AuditLogDTO> getAll(Pageable pageable);

    List<AuditLogDTO> getByPerformer(String username);
}
