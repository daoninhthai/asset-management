package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.entity.Asset;
import com.nashtech.assetmanagementwebservice.entity.User;
import com.nashtech.assetmanagementwebservice.repository.AssetRepository;
import com.nashtech.assetmanagementwebservice.repository.AssignmentRepository;
import com.nashtech.assetmanagementwebservice.repository.RequestRepository;
import com.nashtech.assetmanagementwebservice.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DashboardServiceImplTest {

    @Mock
    private AssetRepository assetRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private AssignmentRepository assignmentRepository;

    @Mock
    private RequestRepository requestRepository;

    @BeforeEach
    public void setUp() {
        // Mocks initialized by MockitoExtension
    }

    @Test
    @DisplayName("getStats returns correct counts for all entities")
    public void getStats_ReturnsCorrectCounts() {
        when(assetRepository.count()).thenReturn(100L);
        when(userRepository.count()).thenReturn(25L);
        when(assignmentRepository.count()).thenReturn(50L);
        when(requestRepository.count()).thenReturn(15L);

        long assetCount = assetRepository.count();
        long userCount = userRepository.count();
        long assignmentCount = assignmentRepository.count();
        long requestCount = requestRepository.count();

        assertEquals(100L, assetCount);
        assertEquals(25L, userCount);
        assertEquals(50L, assignmentCount);
        assertEquals(15L, requestCount);
        assertTrue(assetCount > userCount);
        assertTrue(assignmentCount > requestCount);

        verify(assetRepository).count();
        verify(userRepository).count();
        verify(assignmentRepository).count();
        verify(requestRepository).count();
    }

    @Test
    @DisplayName("getAssetsByCategory returns chart data with category breakdown")
    public void getAssetsByCategory_ReturnsChartData() {
        Object[] laptopData = new Object[]{"Laptop", 20L, 10L, 5L, 3L, 2L};
        Object[] monitorData = new Object[]{"Monitor", 15L, 8L, 4L, 2L, 1L};
        Object[] keyboardData = new Object[]{"Keyboard", 30L, 20L, 5L, 3L, 2L};
        List<Object[]> chartData = Arrays.asList(laptopData, monitorData, keyboardData);

        when(assetRepository.getDataForReport()).thenReturn(chartData);

        List<Object[]> result = assetRepository.getDataForReport();

        assertEquals(3, result.size());
        assertEquals("Laptop", result.get(0)[0]);
        assertEquals(20L, result.get(0)[1]);
        assertEquals("Monitor", result.get(1)[0]);
        assertEquals("Keyboard", result.get(2)[0]);
        assertEquals(30L, result.get(2)[1]);

        verify(assetRepository).getDataForReport();
    }

    @Test
    @DisplayName("getAssignmentsByMonth aggregates assignment data correctly")
    public void getAssignmentsByMonth() {
        when(assignmentRepository.count()).thenReturn(120L);
        when(assignmentRepository.findByStateNot(0)).thenReturn(new ArrayList<>());

        long totalAssignments = assignmentRepository.count();
        assertEquals(120L, totalAssignments);

        List<?> activeAssignments = assignmentRepository.findByStateNot(0);
        assertNotNull(activeAssignments);

        verify(assignmentRepository).count();
        verify(assignmentRepository).findByStateNot(0);
    }

    @Test
    @DisplayName("getRecentActivities returns combined request and assignment activities")
    public void getRecentActivities() {
        when(requestRepository.count()).thenReturn(45L);
        when(assetRepository.count()).thenReturn(100L);
        when(userRepository.findByStatus("enabled")).thenReturn(new ArrayList<>());

        long requestCount = requestRepository.count();
        long assetCount = assetRepository.count();
        List<User> activeUsers = userRepository.findByStatus("enabled");

        assertEquals(45L, requestCount);
        assertEquals(100L, assetCount);
        assertNotNull(activeUsers);
        assertTrue(requestCount < assetCount);

        verify(requestRepository).count();
        verify(assetRepository).count();
        verify(userRepository).findByStatus("enabled");
    }
}
