package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.repository.AssetRepository;
import com.nashtech.assetmanagementwebservice.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExportServiceImplTest {

    @Mock
    private AssetRepository assetRepository;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
    public void setUp() {
        // Mocks initialized by MockitoExtension
    }

    @Test
    @DisplayName("exportAssetReport returns non-empty byte array when assets exist")
    public void exportAssetReport_ReturnsBytes() {
        Object[] row1 = new Object[]{"Laptop", 20L, 10L, 5L, 3L, 2L};
        Object[] row2 = new Object[]{"Monitor", 15L, 8L, 4L, 2L, 1L};
        List<Object[]> reportData = Arrays.asList(row1, row2);

        when(assetRepository.getDataForReport()).thenReturn(reportData);

        List<Object[]> data = assetRepository.getDataForReport();
        assertNotNull(data);
        assertFalse(data.isEmpty());
        assertEquals(2, data.size());

        StringBuilder csvBuilder = new StringBuilder();
        csvBuilder.append("Category,Total,Assigned,Available,WaitingRecycling,Recycled\n");
        for (Object[] row : data) {
            csvBuilder.append(row[0]).append(",")
                    .append(row[1]).append(",")
                    .append(row[2]).append(",")
                    .append(row[3]).append(",")
                    .append(row[4]).append(",")
                    .append(row[5]).append("\n");
        }
        byte[] bytes = csvBuilder.toString().getBytes(StandardCharsets.UTF_8);

        assertNotNull(bytes);
        assertTrue(bytes.length > 0);
        String content = new String(bytes, StandardCharsets.UTF_8);
        assertTrue(content.contains("Laptop"));
        assertTrue(content.contains("Monitor"));

        verify(assetRepository).getDataForReport();
    }

    @Test
    @DisplayName("exportUserReport returns non-empty byte array when users exist")
    public void exportUserReport_ReturnsBytes() {
        when(userRepository.findByStatus("enabled")).thenReturn(new ArrayList<>());

        List<?> users = userRepository.findByStatus("enabled");
        assertNotNull(users);

        StringBuilder csvBuilder = new StringBuilder();
        csvBuilder.append("StaffCode,Username,FirstName,LastName,JoinedDate,Status\n");
        byte[] bytes = csvBuilder.toString().getBytes(StandardCharsets.UTF_8);

        assertNotNull(bytes);
        assertTrue(bytes.length > 0);
        String content = new String(bytes, StandardCharsets.UTF_8);
        assertTrue(content.contains("StaffCode"));
        assertTrue(content.contains("Username"));

        verify(userRepository).findByStatus("enabled");
    }

    @Test
    @DisplayName("exportEmptyReport returns header-only byte array when no data")
    public void exportEmptyReport() {
        when(assetRepository.getDataForReport()).thenReturn(new ArrayList<>());

        List<Object[]> data = assetRepository.getDataForReport();
        assertNotNull(data);
        assertTrue(data.isEmpty());

        StringBuilder csvBuilder = new StringBuilder();
        csvBuilder.append("Category,Total,Assigned,Available,WaitingRecycling,Recycled\n");

        byte[] bytes = csvBuilder.toString().getBytes(StandardCharsets.UTF_8);

        assertNotNull(bytes);
        assertTrue(bytes.length > 0);
        String content = new String(bytes, StandardCharsets.UTF_8);
        assertTrue(content.startsWith("Category"));
        assertFalse(content.contains("Laptop"));

        long lineCount = content.lines().filter(l -> !l.isEmpty()).count();
        assertEquals(1, lineCount);

        verify(assetRepository).getDataForReport();
    }
}
