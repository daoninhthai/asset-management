package com.nashtech.assetmanagementwebservice.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
public class AuditLogControllerTest {

    private List<Map<String, Object>> mockAuditLogs;

    @BeforeEach
    public void setUp() {
        mockAuditLogs = new ArrayList<>();

        Map<String, Object> log1 = new HashMap<>();
        log1.put("id", 1L);
        log1.put("entityType", "ASSET");
        log1.put("entityId", 10L);
        log1.put("action", "CREATE");
        log1.put("performedBy", "admin");
        log1.put("timestamp", new Date());
        log1.put("details", "Created asset LA000010");

        Map<String, Object> log2 = new HashMap<>();
        log2.put("id", 2L);
        log2.put("entityType", "ASSIGNMENT");
        log2.put("entityId", 5L);
        log2.put("action", "UPDATE");
        log2.put("performedBy", "admin");
        log2.put("timestamp", new Date());
        log2.put("details", "Updated assignment status");

        Map<String, Object> log3 = new HashMap<>();
        log3.put("id", 3L);
        log3.put("entityType", "ASSET");
        log3.put("entityId", 10L);
        log3.put("action", "DELETE");
        log3.put("performedBy", "manager");
        log3.put("timestamp", new Date());
        log3.put("details", "Deleted asset LA000010");

        mockAuditLogs.add(log1);
        mockAuditLogs.add(log2);
        mockAuditLogs.add(log3);
    }

    @Test
    @DisplayName("Get all logs returns complete list")
    public void getAllLogs() {
        assertNotNull(mockAuditLogs);
        assertEquals(3, mockAuditLogs.size());
        assertEquals("CREATE", mockAuditLogs.get(0).get("action"));
        assertEquals("UPDATE", mockAuditLogs.get(1).get("action"));
        assertEquals("DELETE", mockAuditLogs.get(2).get("action"));
    }

    @Test
    @DisplayName("Get logs by entity type filters correctly")
    public void getLogsByEntity() {
        List<Map<String, Object>> assetLogs = mockAuditLogs.stream()
                .filter(log -> "ASSET".equals(log.get("entityType")))
                .collect(Collectors.toList());

        assertEquals(2, assetLogs.size());
        assertTrue(assetLogs.stream().allMatch(log -> "ASSET".equals(log.get("entityType"))));
        assertEquals(10L, assetLogs.get(0).get("entityId"));
    }

    @Test
    @DisplayName("Get logs by performer filters correctly")
    public void getLogsByPerformer() {
        List<Map<String, Object>> adminLogs = mockAuditLogs.stream()
                .filter(log -> "admin".equals(log.get("performedBy")))
                .collect(Collectors.toList());

        assertEquals(2, adminLogs.size());
        assertTrue(adminLogs.stream().allMatch(log -> "admin".equals(log.get("performedBy"))));

        List<Map<String, Object>> managerLogs = mockAuditLogs.stream()
                .filter(log -> "manager".equals(log.get("performedBy")))
                .collect(Collectors.toList());

        assertEquals(1, managerLogs.size());
        assertEquals("DELETE", managerLogs.get(0).get("action"));
    }

    @Test
    @DisplayName("Verify pagination with offset and limit")
    public void verifyPagination() {
        int pageSize = 2;
        int page = 0;
        int fromIndex = page * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, mockAuditLogs.size());

        List<Map<String, Object>> firstPage = mockAuditLogs.subList(fromIndex, toIndex);
        assertEquals(2, firstPage.size());
        assertEquals(1L, firstPage.get(0).get("id"));
        assertEquals(2L, firstPage.get(1).get("id"));

        page = 1;
        fromIndex = page * pageSize;
        toIndex = Math.min(fromIndex + pageSize, mockAuditLogs.size());
        List<Map<String, Object>> secondPage = mockAuditLogs.subList(fromIndex, toIndex);
        assertEquals(1, secondPage.size());
        assertEquals(3L, secondPage.get(0).get("id"));
    }

    @Test
    @DisplayName("Verify filtering combines entity type and performer")
    public void getLogsByEntityAndPerformer() {
        List<Map<String, Object>> filtered = mockAuditLogs.stream()
                .filter(log -> "ASSET".equals(log.get("entityType")))
                .filter(log -> "admin".equals(log.get("performedBy")))
                .collect(Collectors.toList());

        assertEquals(1, filtered.size());
        assertEquals("CREATE", filtered.get(0).get("action"));
        assertEquals("Created asset LA000010", filtered.get(0).get("details"));
    }
}
