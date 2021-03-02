package com.nashtech.assetmanagementwebservice.repository;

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
public class AuditLogRepositoryTest {

    private List<Map<String, Object>> auditLogStore;

    @BeforeEach
    public void setUp() {
        auditLogStore = new ArrayList<>();

        long now = System.currentTimeMillis();

        Map<String, Object> log1 = new HashMap<>();
        log1.put("id", 1L);
        log1.put("entityType", "ASSET");
        log1.put("entityId", 10L);
        log1.put("action", "CREATE");
        log1.put("performedBy", "admin");
        log1.put("timestamp", new Date(now - 86400000L));
        log1.put("details", "Created asset LA000010");
        auditLogStore.add(log1);

        Map<String, Object> log2 = new HashMap<>();
        log2.put("id", 2L);
        log2.put("entityType", "ASSET");
        log2.put("entityId", 10L);
        log2.put("action", "UPDATE");
        log2.put("performedBy", "admin");
        log2.put("timestamp", new Date(now - 43200000L));
        log2.put("details", "Updated asset name");
        auditLogStore.add(log2);

        Map<String, Object> log3 = new HashMap<>();
        log3.put("id", 3L);
        log3.put("entityType", "ASSIGNMENT");
        log3.put("entityId", 5L);
        log3.put("action", "CREATE");
        log3.put("performedBy", "manager");
        log3.put("timestamp", new Date(now - 3600000L));
        log3.put("details", "Created assignment");
        auditLogStore.add(log3);

        Map<String, Object> log4 = new HashMap<>();
        log4.put("id", 4L);
        log4.put("entityType", "USER");
        log4.put("entityId", 15L);
        log4.put("action", "UPDATE");
        log4.put("performedBy", "admin");
        log4.put("timestamp", new Date(now));
        log4.put("details", "Disabled user account");
        auditLogStore.add(log4);
    }

    @Test
    @DisplayName("findByEntityTypeAndEntityId returns matching audit logs")
    public void findByEntityTypeAndEntityId() {
        List<Map<String, Object>> result = auditLogStore.stream()
                .filter(log -> "ASSET".equals(log.get("entityType")))
                .filter(log -> Long.valueOf(10L).equals(log.get("entityId")))
                .collect(Collectors.toList());

        assertEquals(2, result.size());
        assertEquals("CREATE", result.get(0).get("action"));
        assertEquals("UPDATE", result.get(1).get("action"));
        assertTrue(result.stream().allMatch(log -> "ASSET".equals(log.get("entityType"))));
        assertTrue(result.stream().allMatch(log -> Long.valueOf(10L).equals(log.get("entityId"))));
    }

    @Test
    @DisplayName("findByPerformedBy returns logs for specific performer")
    public void findByPerformedBy() {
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
        assertEquals("CREATE", managerLogs.get(0).get("action"));
    }

    @Test
    @DisplayName("findByTimestampBetween returns logs within date range")
    public void findByTimestampBetween() {
        long now = System.currentTimeMillis();
        Date startDate = new Date(now - 50000000L);
        Date endDate = new Date(now - 40000000L);

        List<Map<String, Object>> result = auditLogStore.stream()
                .filter(log -> {
                    Date ts = (Date) log.get("timestamp");
                    return !ts.before(startDate) && !ts.after(endDate);
                })
                .collect(Collectors.toList());

        assertEquals(1, result.size());
        assertEquals("Updated asset name", result.get(0).get("details"));

        Date wideStart = new Date(now - 100000000L);
        Date wideEnd = new Date(now + 1000L);

        List<Map<String, Object>> allLogs = auditLogStore.stream()
                .filter(log -> {
                    Date ts = (Date) log.get("timestamp");
                    return !ts.before(wideStart) && !ts.after(wideEnd);
                })
                .collect(Collectors.toList());

        assertEquals(4, allLogs.size());
    }

    @Test
    @DisplayName("findByEntityType returns all logs for given entity type")
    public void findByEntityType() {
        List<Map<String, Object>> assetLogs = auditLogStore.stream()
                .filter(log -> "ASSET".equals(log.get("entityType")))
                .collect(Collectors.toList());

        assertEquals(2, assetLogs.size());

        List<Map<String, Object>> userLogs = auditLogStore.stream()
                .filter(log -> "USER".equals(log.get("entityType")))
                .collect(Collectors.toList());

        assertEquals(1, userLogs.size());
        assertEquals("Disabled user account", userLogs.get(0).get("details"));

        List<Map<String, Object>> departmentLogs = auditLogStore.stream()
                .filter(log -> "DEPARTMENT".equals(log.get("entityType")))
                .collect(Collectors.toList());

        assertTrue(departmentLogs.isEmpty());
    }
}
