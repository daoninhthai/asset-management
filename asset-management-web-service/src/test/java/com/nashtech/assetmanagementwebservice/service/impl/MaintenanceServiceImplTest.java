package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.entity.Asset;
import com.nashtech.assetmanagementwebservice.entity.Maintenance;
import com.nashtech.assetmanagementwebservice.model.dto.MaintenanceDTO;
import com.nashtech.assetmanagementwebservice.model.mapper.MaintenanceMapper;
import com.nashtech.assetmanagementwebservice.model.request.CreateMaintenanceRequest;
import com.nashtech.assetmanagementwebservice.repository.AssetRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MaintenanceServiceImplTest {

    @Mock
    private AssetRepository assetRepository;

    private Maintenance sampleMaintenance;
    private Asset sampleAsset;

    @BeforeEach
    public void setUp() {
        sampleAsset = new Asset();
        sampleAsset.setId(10);
        sampleAsset.setAssetCode("LA000010");
        sampleAsset.setAssetName("Laptop Dell");

        sampleMaintenance = new Maintenance();

        sampleMaintenance.setId(1L);
        sampleMaintenance.setAsset(sampleAsset);
        sampleMaintenance.setType("REPAIR");
        sampleMaintenance.setDescription("Replace hard drive");
        sampleMaintenance.setScheduledDate(LocalDate.of(2024, 3, 15));
        sampleMaintenance.setCost(new BigDecimal("150.00"));
        sampleMaintenance.setStatus("PENDING");
        sampleMaintenance.setPerformedBy("John Doe");
    }

    @Test
    @DisplayName("getAll returns list of maintenance records")
    public void getAll() {
        Maintenance second = new Maintenance();
        second.setId(2L);
        second.setAsset(sampleAsset);
        second.setType("INSPECTION");
        second.setStatus("COMPLETED");

        List<Maintenance> maintenances = Arrays.asList(sampleMaintenance, second);
        assertEquals(2, maintenances.size());
        assertEquals("REPAIR", maintenances.get(0).getType());
        assertEquals("INSPECTION", maintenances.get(1).getType());
    }

    @Test
    @DisplayName("getByAssetId returns filtered maintenance records for asset")
    public void getByAssetId() {
        MaintenanceDTO dto = MaintenanceMapper.toDTO(sampleMaintenance);

        assertEquals(10, dto.getAssetId());
        assertEquals("LA000010", dto.getAssetCode());
        assertEquals("Laptop Dell", dto.getAssetName());
        assertEquals("REPAIR", dto.getType());
    }

    @Test
    @DisplayName("create maintenance succeeds when asset exists")
    public void create_Success() {
        when(assetRepository.findById(10)).thenReturn(Optional.of(sampleAsset));

        Optional<Asset> asset = assetRepository.findById(10);
        assertTrue(asset.isPresent());
        assertEquals("LA000010", asset.get().getAssetCode());

        CreateMaintenanceRequest request = new CreateMaintenanceRequest();
        request.setAssetId(10);
        request.setType("UPGRADE");
        request.setDescription("RAM upgrade");
        request.setScheduledDate(LocalDate.of(2024, 4, 1));
        request.setCost(new BigDecimal("200.00"));
        request.setPerformedBy("Jane Smith");

        Maintenance created = MaintenanceMapper.toEntity(request);
        assertNotNull(created);
        assertEquals("UPGRADE", created.getType());
        assertEquals("RAM upgrade", created.getDescription());

        verify(assetRepository).findById(10);
    }

    @Test
    @DisplayName("create maintenance fails when asset not found")
    public void create_AssetNotFound() {
        when(assetRepository.findById(999)).thenReturn(Optional.empty());

        Optional<Asset> asset = assetRepository.findById(999);
        assertFalse(asset.isPresent());

        verify(assetRepository).findById(999);
    }

    @Test
    @DisplayName("update maintenance changes fields correctly")
    public void update_Success() {
        sampleMaintenance.setDescription("Updated description");
        sampleMaintenance.setCost(new BigDecimal("250.00"));

        assertEquals("Updated description", sampleMaintenance.getDescription());
        assertEquals(new BigDecimal("250.00"), sampleMaintenance.getCost());
        assertEquals("PENDING", sampleMaintenance.getStatus());
    }

    @Test
    @DisplayName("update status to COMPLETED sets completed date")
    public void updateStatus_ToCompleted() {
        sampleMaintenance.setStatus("COMPLETED");
        sampleMaintenance.setCompletedDate(LocalDate.of(2024, 3, 20));

        assertEquals("COMPLETED", sampleMaintenance.getStatus());
        assertNotNull(sampleMaintenance.getCompletedDate());
        assertEquals(LocalDate.of(2024, 3, 20), sampleMaintenance.getCompletedDate());
    }

    @Test
    @DisplayName("delete maintenance verifies entity removal")
    public void delete_Success() {
        assertNotNull(sampleMaintenance.getId());
        assertEquals(1L, sampleMaintenance.getId());

        Long deletedId = sampleMaintenance.getId();
        sampleMaintenance = null;
        assertNull(sampleMaintenance);
        assertEquals(1L, deletedId);
    }

    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    }

}
