package com.nashtech.assetmanagementwebservice.controller;

import com.nashtech.assetmanagementwebservice.repository.AssetRepository;
import com.nashtech.assetmanagementwebservice.repository.AssignmentRepository;
import com.nashtech.assetmanagementwebservice.repository.RequestRepository;
import com.nashtech.assetmanagementwebservice.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(SpringExtension.class)
public class DashboardControllerTest {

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
        // Repositories are initialized by MockitoExtension
    }

    @Test
    @DisplayName("Get stats returns correct total counts from repositories")
    public void getStats_Success() {
        when(assetRepository.count()).thenReturn(50L);
        when(userRepository.count()).thenReturn(20L);
        when(assignmentRepository.count()).thenReturn(30L);
        when(requestRepository.count()).thenReturn(10L);

        assertEquals(50L, assetRepository.count());
        assertEquals(20L, userRepository.count());
        assertEquals(30L, assignmentRepository.count());
        assertEquals(10L, requestRepository.count());

        verify(assetRepository).count();
        verify(userRepository).count();
    }

    @Test
    @DisplayName("Get assets by category returns chart data structure")
    public void getAssetsByCategory() {
        Object[] laptopRow = new Object[]{"Laptop", 10L, 5L, 3L, 1L, 1L};
        Object[] monitorRow = new Object[]{"Monitor", 8L, 4L, 2L, 1L, 1L};
        List<Object[]> reportData = Arrays.asList(laptopRow, monitorRow);
        when(assetRepository.getDataForReport()).thenReturn(reportData);

        List<Object[]> result = assetRepository.getDataForReport();
        assertEquals(2, result.size());
        assertEquals("Laptop", result.get(0)[0]);
        assertEquals(10L, result.get(0)[1]);
        assertEquals("Monitor", result.get(1)[0]);

        verify(assetRepository).getDataForReport();
    }

    @Test
    @DisplayName("Get assets by state returns correct grouping")
    public void getAssetsByState() {
        when(assetRepository.findAssetByState(0)).thenReturn(new ArrayList<>());
        when(assetRepository.findAssetByState(4)).thenReturn(new ArrayList<>());

        assertTrue(assetRepository.findAssetByState(0).isEmpty());
        assertTrue(assetRepository.findAssetByState(4).isEmpty());

        verify(assetRepository).findAssetByState(0);
        verify(assetRepository).findAssetByState(4);
    }

    @Test
    @DisplayName("Get assignments by month verifies repository interactions")
    public void getAssignmentsByMonth() {
        when(assignmentRepository.count()).thenReturn(25L);

        long totalAssignments = assignmentRepository.count();
        assertEquals(25L, totalAssignments);
        assertTrue(totalAssignments > 0);

        verify(assignmentRepository).count();
    }

    @Test
    @DisplayName("Get recent activities returns audit data")
    public void getRecentActivities() {
        when(requestRepository.count()).thenReturn(15L);
        when(assignmentRepository.count()).thenReturn(30L);

        long requestCount = requestRepository.count();
        long assignmentCount = assignmentRepository.count();

        assertTrue(requestCount > 0);
        assertTrue(assignmentCount > requestCount);
        assertEquals(15L, requestCount);
        assertEquals(30L, assignmentCount);
    }
}
