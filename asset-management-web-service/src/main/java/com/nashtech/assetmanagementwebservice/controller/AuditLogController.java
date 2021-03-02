package com.nashtech.assetmanagementwebservice.controller;

import com.nashtech.assetmanagementwebservice.model.dto.AuditLogDTO;
import com.nashtech.assetmanagementwebservice.service.AuditLogService;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class AuditLogController {

    private final AuditLogService auditLogService;

    private static final Logger logger = LoggerFactory.getLogger(AuditLogController.class);

    @Autowired
    public AuditLogController(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }

    @ApiOperation(value = "Get All Audit Logs (Paginated)", response = AuditLogDTO.class, responseContainer = "Page")
    @GetMapping(value = "/audit-logs", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Page<AuditLogDTO>> getAllAuditLogs(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size) {
        logger.info("Execute getAllAuditLogs() inside AuditLogController");
        Pageable pageable = PageRequest.of(page, size);
        Page<AuditLogDTO> auditLogs = auditLogService.getAll(pageable);
        logger.info("Executed successful!");
        return ResponseEntity.ok(auditLogs);
    }

    @ApiOperation(value = "Get Audit Logs By Entity Type and Id", response = AuditLogDTO.class, responseContainer = "List")
    @GetMapping(value = "/audit-logs/entity/{entityType}/{entityId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<AuditLogDTO>> getByEntity(@PathVariable String entityType,
                                                         @PathVariable Long entityId) {
        logger.info("Execute getByEntity() inside AuditLogController");
        List<AuditLogDTO> auditLogs = auditLogService.getByEntity(entityType, entityId);
        logger.info("Executed successful!");
        return ResponseEntity.ok(auditLogs);
    }

    @ApiOperation(value = "Get Audit Logs By Performer", response = AuditLogDTO.class, responseContainer = "List")
    @GetMapping(value = "/audit-logs/performer/{username}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<AuditLogDTO>> getByPerformer(@PathVariable String username) {
        logger.info("Execute getByPerformer() inside AuditLogController");
        List<AuditLogDTO> auditLogs = auditLogService.getByPerformer(username);
        logger.info("Executed successful!");
        return ResponseEntity.ok(auditLogs);
    }
}
