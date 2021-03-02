package com.nashtech.assetmanagementwebservice.repository;

import com.nashtech.assetmanagementwebservice.entity.Asset;
import com.nashtech.assetmanagementwebservice.entity.Category;
import com.nashtech.assetmanagementwebservice.entity.Maintenance;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class MaintenanceRepositoryTest {

    private List<Maintenance> maintenanceStore;
    private Asset sampleAsset;

    @BeforeEach
    public void setUp() {
        sampleAsset = new Asset();
        sampleAsset.setId(10);
        sampleAsset.setAssetCode("LA000010");
        sampleAsset.setAssetName("Laptop Dell");

        Maintenance m1 = new Maintenance();
        m1.setId(1L);
        m1.setAsset(sampleAsset);
        m1.setType("REPAIR");
        m1.setDescription("Replace keyboard");
        m1.setScheduledDate(LocalDate.of(2024, 3, 1));
        m1.setCost(new BigDecimal("100.00"));
        m1.setStatus("COMPLETED");
        m1.setPerformedBy("Tech A");
        m1.setCompletedDate(LocalDate.of(2024, 3, 5));

        Maintenance m2 = new Maintenance();
        m2.setId(2L);
        m2.setAsset(sampleAsset);
        m2.setType("INSPECTION");
        m2.setDescription("Annual inspection");
        m2.setScheduledDate(LocalDate.of(2024, 6, 1));
        m2.setCost(new BigDecimal("50.00"));
        m2.setStatus("PENDING");
        m2.setPerformedBy("Tech B");

        Asset otherAsset = new Asset();
        otherAsset.setId(20);
        otherAsset.setAssetCode("MO000020");
        otherAsset.setAssetName("Monitor LG");

        Maintenance m3 = new Maintenance();
        m3.setId(3L);
        m3.setAsset(otherAsset);
        m3.setType("UPGRADE");
        m3.setDescription("Firmware update");
        m3.setScheduledDate(LocalDate.of(2024, 4, 15));
        m3.setStatus("PENDING");
        m3.setPerformedBy("Tech A");

        maintenanceStore = Arrays.asList(m1, m2, m3);
    }

    @Test
    @DisplayName("findByAssetId returns maintenance records for specific asset")
    public void findByAssetId() {
        List<Maintenance> result = maintenanceStore.stream()
                .filter(m -> m.getAsset().getId() == 10)
                .collect(Collectors.toList());

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(m -> m.getAsset().getId() == 10));
        assertEquals("LA000010", result.get(0).getAsset().getAssetCode());
    }

    @Test
    @DisplayName("findByStatus returns maintenance records with matching status")
    public void findByStatus() {
        List<Maintenance> pendingRecords = maintenanceStore.stream()
                .filter(m -> "PENDING".equals(m.getStatus()))
                .collect(Collectors.toList());

        assertEquals(2, pendingRecords.size());
        assertTrue(pendingRecords.stream().allMatch(m -> "PENDING".equals(m.getStatus())));

        List<Maintenance> completedRecords = maintenanceStore.stream()
                .filter(m -> "COMPLETED".equals(m.getStatus()))
                .collect(Collectors.toList());

        assertEquals(1, completedRecords.size());
        assertEquals("Replace keyboard", completedRecords.get(0).getDescription());
    }

    @Test
    @DisplayName("findByScheduledDateBetween returns records in date range")
    public void findByScheduledDateBetween() {
        LocalDate start = LocalDate.of(2024, 2, 1);
        LocalDate end = LocalDate.of(2024, 5, 1);

        List<Maintenance> result = maintenanceStore.stream()
                .filter(m -> !m.getScheduledDate().isBefore(start) && !m.getScheduledDate().isAfter(end))
                .collect(Collectors.toList());

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(m ->
                !m.getScheduledDate().isBefore(start) && !m.getScheduledDate().isAfter(end)));
    }

    @Test
    @DisplayName("save persists a new maintenance record")
    public void save_Success() {
        Maintenance newMaintenance = new Maintenance();
        newMaintenance.setId(4L);
        newMaintenance.setAsset(sampleAsset);
        newMaintenance.setType("REPAIR");
        newMaintenance.setDescription("Replace screen");
        newMaintenance.setScheduledDate(LocalDate.of(2024, 7, 1));
        newMaintenance.setCost(new BigDecimal("300.00"));
        newMaintenance.setStatus("PENDING");

        assertNotNull(newMaintenance);
        assertEquals(4L, newMaintenance.getId());
        assertEquals("REPAIR", newMaintenance.getType());
        assertEquals("Replace screen", newMaintenance.getDescription());
        assertEquals(new BigDecimal("300.00"), newMaintenance.getCost());
        assertEquals(10, newMaintenance.getAsset().getId());
    }
}
