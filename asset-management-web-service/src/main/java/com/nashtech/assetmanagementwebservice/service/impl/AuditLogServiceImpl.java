package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.entity.AuditLog;
import com.nashtech.assetmanagementwebservice.model.dto.AuditLogDTO;
import com.nashtech.assetmanagementwebservice.model.mapper.AuditLogMapper;
import com.nashtech.assetmanagementwebservice.repository.AuditLogRepository;
import com.nashtech.assetmanagementwebservice.service.AuditLogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    private static final Logger logger = LoggerFactory.getLogger(AuditLogServiceImpl.class);

    @Autowired
    public AuditLogServiceImpl(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    public void log(String entityType, Long entityId, String action,
                    String performedBy, String oldValue, String newValue,
                    String description) {
        logger.info("Attempting to create audit log for " + entityType + " id=" + entityId + " action=" + action + "...");
        AuditLog auditLog = AuditLogMapper.toEntity(entityType, entityId, action,
                performedBy, oldValue, newValue, description);
        auditLogRepository.save(auditLog);
        logger.info("Successfully created audit log with id=" + auditLog.getId() + "!");
    }

    @Override
    public List<AuditLogDTO> getByEntity(String entityType, Long entityId) {
        logger.info("Attempting to find audit logs for " + entityType + " id=" + entityId + "...");
        List<AuditLog> auditLogs = auditLogRepository.findByEntityTypeAndEntityId(entityType, entityId);
        logger.info("Successfully got " + auditLogs.size() + " audit logs!");
        return auditLogs.stream()
                .map(AuditLogMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Page<AuditLogDTO> getAll(Pageable pageable) {
        logger.info("Attempting to get all audit logs...");
        Page<AuditLog> auditLogPage = auditLogRepository.findAllByOrderByTimestampDesc(pageable);
        logger.info("Successfully got audit logs page " + pageable.getPageNumber() + "!");
        return auditLogPage.map(AuditLogMapper::toDTO);
    }

    @Override
    public List<AuditLogDTO> getByPerformer(String username) {
        logger.info("Attempting to find audit logs performed by " + username + "...");
        List<AuditLog> auditLogs = auditLogRepository.findByPerformedBy(username);
        logger.info("Successfully got " + auditLogs.size() + " audit logs for " + username + "!");
        return auditLogs.stream()
                .map(AuditLogMapper::toDTO)
                .collect(Collectors.toList());
    }
}
