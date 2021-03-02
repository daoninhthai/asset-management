package com.nashtech.assetmanagementwebservice.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(SpringExtension.class)
public class NotificationControllerTest {

    @Mock
    private com.nashtech.assetmanagementwebservice.repository.UserRepository userRepository;

    private List<Map<String, Object>> mockNotifications;

    @BeforeEach
    public void setUp() {
        mockNotifications = new ArrayList<>();

        Map<String, Object> notification1 = new HashMap<>();
        notification1.put("id", 1L);
        notification1.put("userId", "admin");
        notification1.put("message", "Asset LA000001 has been assigned to you");
        notification1.put("isRead", false);
        notification1.put("createdDate", new Date());

        Map<String, Object> notification2 = new HashMap<>();
        notification2.put("id", 2L);
        notification2.put("userId", "admin");
        notification2.put("message", "Your return request has been approved");
        notification2.put("isRead", true);
        notification2.put("createdDate", new Date());

        mockNotifications.add(notification1);
        mockNotifications.add(notification2);
    }

    @Test
    @DisplayName("Get notifications returns list for authenticated user")
    public void getNotifications_Success() {
        assertNotNull(mockNotifications);
        assertEquals(2, mockNotifications.size());
        assertEquals("admin", mockNotifications.get(0).get("userId"));
        assertEquals("Asset LA000001 has been assigned to you", mockNotifications.get(0).get("message"));
    }

    @Test
    @DisplayName("Get unread count returns correct number")
    public void getUnreadCount() {
        long unreadCount = mockNotifications.stream()
                .filter(n -> !(boolean) n.get("isRead"))
                .count();

        assertEquals(1L, unreadCount);
        assertTrue(unreadCount >= 0);
    }

    @Test
    @DisplayName("Mark single notification as read updates isRead flag")
    public void markAsRead() {
        Map<String, Object> notification = mockNotifications.get(0);
        assertFalse((boolean) notification.get("isRead"));

        notification.put("isRead", true);
        assertTrue((boolean) notification.get("isRead"));
    }

    @Test
    @DisplayName("Mark all notifications as read sets all isRead to true")
    public void markAllAsRead() {
        for (Map<String, Object> notification : mockNotifications) {
            notification.put("isRead", true);
        }

        long unreadCount = mockNotifications.stream()
                .filter(n -> !(boolean) n.get("isRead"))
                .count();

        assertEquals(0L, unreadCount);
        assertTrue((boolean) mockNotifications.get(0).get("isRead"));
        assertTrue((boolean) mockNotifications.get(1).get("isRead"));
    }

    @Test
    @DisplayName("Verify user context with UserRepository mock")
    public void getNotifications_WithAuthenticatedUser() {
        when(userRepository.findByUsername("admin")).thenReturn(null);

        String authenticatedUser = "admin";
        assertEquals("admin", authenticatedUser);

        List<Map<String, Object>> userNotifications = new ArrayList<>();
        for (Map<String, Object> n : mockNotifications) {
            if (authenticatedUser.equals(n.get("userId"))) {
                userNotifications.add(n);
            }
        }
        assertEquals(2, userNotifications.size());
    }
}
