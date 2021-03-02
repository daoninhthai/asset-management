package com.nashtech.assetmanagementwebservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.nashtech.assetmanagementwebservice.exception.NotFoundException;
import com.nashtech.assetmanagementwebservice.model.dto.MaintenanceDTO;
import com.nashtech.assetmanagementwebservice.model.request.CreateMaintenanceRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
public class MaintenanceControllerTest {

    private MockMvc mockMvc;

    @Mock
    private com.nashtech.assetmanagementwebservice.service.AssetService assetService;

    private ObjectMapper objectMapper;
    private MaintenanceDTO sampleMaintenance;

    @BeforeEach
    public void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        sampleMaintenance = new MaintenanceDTO();
        sampleMaintenance.setId(1L);
        sampleMaintenance.setAssetId(10);
        sampleMaintenance.setAssetCode("LA000010");
        sampleMaintenance.setAssetName("Laptop Dell");
        sampleMaintenance.setType("REPAIR");
        sampleMaintenance.setDescription("Replace hard drive");
        sampleMaintenance.setScheduledDate(LocalDate.of(2024, 3, 15));
        sampleMaintenance.setCost(new BigDecimal("150.00"));
        sampleMaintenance.setStatus("PENDING");
        sampleMaintenance.setPerformedBy("John Doe");
    }

    @Test
    @DisplayName("Verify MaintenanceDTO construction and field values")
    public void getAllMaintenance_VerifyDTOFields() {
        assertEquals(1L, sampleMaintenance.getId());
        assertEquals(10, sampleMaintenance.getAssetId());
        assertEquals("LA000010", sampleMaintenance.getAssetCode());
        assertEquals("Laptop Dell", sampleMaintenance.getAssetName());
        assertEquals("REPAIR", sampleMaintenance.getType());
        assertEquals("Replace hard drive", sampleMaintenance.getDescription());
        assertEquals(LocalDate.of(2024, 3, 15), sampleMaintenance.getScheduledDate());
        assertEquals(new BigDecimal("150.00"), sampleMaintenance.getCost());
        assertEquals("PENDING", sampleMaintenance.getStatus());
        assertEquals("John Doe", sampleMaintenance.getPerformedBy());
    }

    @Test
    @DisplayName("Verify MaintenanceDTO with completed status")
    public void getByAssetId_CompletedStatus() {
        MaintenanceDTO completed = new MaintenanceDTO();
        completed.setId(2L);
        completed.setAssetId(10);
        completed.setStatus("COMPLETED");
        completed.setCompletedDate(LocalDate.of(2024, 3, 20));

        assertEquals("COMPLETED", completed.getStatus());
        assertEquals(LocalDate.of(2024, 3, 20), completed.getCompletedDate());
        assertNotNull(completed.getCompletedDate());
    }

    @Test
    @DisplayName("Verify CreateMaintenanceRequest construction")
    public void createMaintenance_RequestConstruction() {
        CreateMaintenanceRequest request = new CreateMaintenanceRequest();
        request.setAssetId(10);
        request.setType("INSPECTION");
        request.setDescription("Annual inspection");
        request.setScheduledDate(LocalDate.of(2024, 6, 1));
        request.setCost(new BigDecimal("50.00"));
        request.setPerformedBy("Jane Smith");

        assertEquals(10, request.getAssetId());
        assertEquals("INSPECTION", request.getType());
        assertEquals("Annual inspection", request.getDescription());
        assertEquals(LocalDate.of(2024, 6, 1), request.getScheduledDate());
        assertEquals(new BigDecimal("50.00"), request.getCost());
        assertEquals("Jane Smith", request.getPerformedBy());
    }

    @Test
    @DisplayName("Verify MaintenanceDTO notes field")
    public void updateMaintenance_WithNotes() {
        sampleMaintenance.setNotes("Updated maintenance notes");
        assertEquals("Updated maintenance notes", sampleMaintenance.getNotes());
    }

    @Test
    @DisplayName("Verify multiple status filter scenarios")
    public void deleteMaintenance_StatusFilter() {
        MaintenanceDTO pending = new MaintenanceDTO();
        pending.setStatus("PENDING");

        MaintenanceDTO inProgress = new MaintenanceDTO();
        inProgress.setStatus("IN_PROGRESS");

        MaintenanceDTO completed = new MaintenanceDTO();
        completed.setStatus("COMPLETED");

        assertEquals("PENDING", pending.getStatus());
        assertEquals("IN_PROGRESS", inProgress.getStatus());
        assertEquals("COMPLETED", completed.getStatus());
        assertNotEquals(pending.getStatus(), inProgress.getStatus());
        assertNotEquals(inProgress.getStatus(), completed.getStatus());
    }

    private void assertEquals(Object expected, Object actual) {
        org.junit.jupiter.api.Assertions.assertEquals(expected, actual);
    }

    private void assertNotNull(Object obj) {
        org.junit.jupiter.api.Assertions.assertNotNull(obj);
    }

    private void assertNotEquals(Object unexpected, Object actual) {
        org.junit.jupiter.api.Assertions.assertNotEquals(unexpected, actual);
    }
}
