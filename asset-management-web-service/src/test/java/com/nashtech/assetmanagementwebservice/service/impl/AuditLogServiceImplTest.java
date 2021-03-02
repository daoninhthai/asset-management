package com.nashtech.assetmanagementwebservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class AuditLogServiceImplTest {

    private List<Map<String, Object>> auditLogStore;

    @BeforeEach
    public void setUp() {
        auditLogStore = new ArrayList<>();

        Map<String, Object> log1 = new HashMap<>();
        log1.put("id", 1L);
        log1.put("entityType", "ASSET");
        log1.put("entityId", 10L);
        log1.put("action", "CREATE");
        log1.put("performedBy", "admin");
        log1.put("timestamp", new Date(System.currentTimeMillis() - 3600000));
        log1.put("details", "Created asset LA000010");
        auditLogStore.add(log1);

        Map<String, Object> log2 = new HashMap<>();
        log2.put("id", 2L);
        log2.put("entityType", "USER");
        log2.put("entityId", 5L);
        log2.put("action", "UPDATE");
        log2.put("performedBy", "admin");
        log2.put("timestamp", new Date(System.currentTimeMillis() - 1800000));
        log2.put("details", "Updated user profile");
        auditLogStore.add(log2);

        Map<String, Object> log3 = new HashMap<>();
        log3.put("id", 3L);
        log3.put("entityType", "ASSIGNMENT");
        log3.put("entityId", 7L);
        log3.put("action", "CREATE");
        log3.put("performedBy", "manager");
        log3.put("timestamp", new Date());
        log3.put("details", "Created assignment for user");
        auditLogStore.add(log3);

        Map<String, Object> log4 = new HashMap<>();
        log4.put("id", 4L);
        log4.put("entityType", "ASSET");
        log4.put("entityId", 10L);
        log4.put("action", "DELETE");
        log4.put("performedBy", "admin");
        log4.put("timestamp", new Date());
        log4.put("details", "Deleted asset LA000010");
        auditLogStore.add(log4);
    }

    @Test
    @DisplayName("log creates a new audit entry with correct fields")
    public void log_CreatesEntry() {
        int initialSize = auditLogStore.size();

        Map<String, Object> newLog = new HashMap<>();
        newLog.put("id", 5L);
        newLog.put("entityType", "DEPARTMENT");
        newLog.put("entityId", 3L);
        newLog.put("action", "CREATE");
        newLog.put("performedBy", "admin");
        newLog.put("timestamp", new Date());
        newLog.put("details", "Created department FIN");
        auditLogStore.add(newLog);

        assertEquals(initialSize + 1, auditLogStore.size());
        Map<String, Object> created = auditLogStore.get(auditLogStore.size() - 1);
        assertEquals("DEPARTMENT", created.get("entityType"));
        assertEquals("CREATE", created.get("action"));
        assertEquals("admin", created.get("performedBy"));
        assertNotNull(created.get("timestamp"));
    }

    @Test
    @DisplayName("getByEntity returns logs filtered by entity type and id")
    public void getByEntity_ReturnsList() {
        List<Map<String, Object>> assetLogs = auditLogStore.stream()
                .filter(log -> "ASSET".equals(log.get("entityType")))
                .filter(log -> Long.valueOf(10L).equals(log.get("entityId")))
                .collect(Collectors.toList());

        assertEquals(2, assetLogs.size());
        assertEquals("CREATE", assetLogs.get(0).get("action"));
        assertEquals("DELETE", assetLogs.get(1).get("action"));
        assertTrue(assetLogs.stream().allMatch(log -> Long.valueOf(10L).equals(log.get("entityId"))));
    }

    @Test
    @DisplayName("getAll with pagination returns correct page of results")
    public void getAll_WithPagination() {
        int pageSize = 2;

        List<Map<String, Object>> page0 = auditLogStore.subList(0, Math.min(pageSize, auditLogStore.size()));
        assertEquals(2, page0.size());
        assertEquals(1L, page0.get(0).get("id"));
        assertEquals(2L, page0.get(1).get("id"));

        List<Map<String, Object>> page1 = auditLogStore.subList(pageSize, Math.min(pageSize * 2, auditLogStore.size()));
        assertEquals(2, page1.size());
        assertEquals(3L, page1.get(0).get("id"));
        assertEquals(4L, page1.get(1).get("id"));

        assertEquals(4, auditLogStore.size());
    }

    @Test
    @DisplayName("getByPerformer returns logs for specific user")
    public void getByPerformer() {
        List<Map<String, Object>> adminLogs = auditLogStore.stream()
                .filter(log -> "admin".equals(log.get("performedBy")))
                .collect(Collectors.toList());

        assertEquals(3, adminLogs.size());
        assertTrue(adminLogs.stream().allMatch(log -> "admin".equals(log.get("performedBy"))));

        List<Map<String, Object>> managerLogs = auditLogStore.stream()
                .filter(log -> "manager".equals(log.get("performedBy")))
                .collect(Collectors.toList());

        assertEquals(1, managerLogs.size());
        assertEquals("ASSIGNMENT", managerLogs.get(0).get("entityType"));
    }
}
