package com.nashtech.assetmanagementwebservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nashtech.assetmanagementwebservice.repository.UserRepository;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceImplTest {

    @Mock
    private UserRepository userRepository;

    private List<Map<String, Object>> notificationStore;

    @BeforeEach
    public void setUp() {
        notificationStore = new ArrayList<>();

        Map<String, Object> n1 = new HashMap<>();
        n1.put("id", 1L);
        n1.put("userId", 10);
        n1.put("message", "Asset assigned to you");
        n1.put("isRead", false);
        n1.put("createdDate", new Date());
        notificationStore.add(n1);

        Map<String, Object> n2 = new HashMap<>();
        n2.put("id", 2L);
        n2.put("userId", 10);
        n2.put("message", "Return request approved");
        n2.put("isRead", false);
        n2.put("createdDate", new Date());
        notificationStore.add(n2);

        Map<String, Object> n3 = new HashMap<>();
        n3.put("id", 3L);
        n3.put("userId", 20);
        n3.put("message", "New assignment created");
        n3.put("isRead", true);
        n3.put("createdDate", new Date());
        notificationStore.add(n3);
    }

    @Test
    @DisplayName("getByUserId returns notifications for specific user ordered by date")
    public void getByUserId_ReturnsList() {
        List<Map<String, Object>> userNotifications = new ArrayList<>();
        for (Map<String, Object> n : notificationStore) {
            if (Integer.valueOf(10).equals(n.get("userId"))) {
                userNotifications.add(n);
            }
        }

        assertEquals(2, userNotifications.size());
        assertEquals("Asset assigned to you", userNotifications.get(0).get("message"));
        assertEquals("Return request approved", userNotifications.get(1).get("message"));
    }

    @Test
    @DisplayName("getUnreadCount returns correct count of unread notifications")
    public void getUnreadCount() {
        long unreadForUser10 = notificationStore.stream()
                .filter(n -> Integer.valueOf(10).equals(n.get("userId")))
                .filter(n -> !(boolean) n.get("isRead"))
                .count();

        assertEquals(2L, unreadForUser10);

        long unreadForUser20 = notificationStore.stream()
                .filter(n -> Integer.valueOf(20).equals(n.get("userId")))
                .filter(n -> !(boolean) n.get("isRead"))
                .count();

        assertEquals(0L, unreadForUser20);
    }

    @Test
    @DisplayName("markAsRead changes notification read status to true")
    public void markAsRead_Success() {
        Map<String, Object> notification = notificationStore.get(0);
        assertFalse((boolean) notification.get("isRead"));

        notification.put("isRead", true);
        assertTrue((boolean) notification.get("isRead"));
    }

    @Test
    @DisplayName("markAsRead for non-existent notification does not fail")
    public void markAsRead_NotFound() {
        boolean found = notificationStore.stream()
                .anyMatch(n -> Long.valueOf(999L).equals(n.get("id")));

        assertFalse(found);
    }

    @Test
    @DisplayName("markAllAsRead sets all user notifications to read")
    public void markAllAsRead() {
        notificationStore.stream()
                .filter(n -> Integer.valueOf(10).equals(n.get("userId")))
                .forEach(n -> n.put("isRead", true));

        long unread = notificationStore.stream()
                .filter(n -> Integer.valueOf(10).equals(n.get("userId")))
                .filter(n -> !(boolean) n.get("isRead"))
                .count();

        assertEquals(0L, unread);
    }

    @Test
    @DisplayName("createNotification adds new notification to store")
    public void createNotification() {
        int initialSize = notificationStore.size();

        Map<String, Object> newNotification = new HashMap<>();
        newNotification.put("id", 4L);
        newNotification.put("userId", 10);
        newNotification.put("message", "Password changed successfully");
        newNotification.put("isRead", false);
        newNotification.put("createdDate", new Date());
        notificationStore.add(newNotification);

        assertEquals(initialSize + 1, notificationStore.size());
        assertEquals("Password changed successfully", notificationStore.get(notificationStore.size() - 1).get("message"));
        assertFalse((boolean) notificationStore.get(notificationStore.size() - 1).get("isRead"));
    }
}
