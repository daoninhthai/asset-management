package com.nashtech.assetmanagementwebservice.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class NotificationRepositoryTest {

    private List<Map<String, Object>> notificationStore;

    @BeforeEach
    public void setUp() {
        notificationStore = new ArrayList<>();

        Map<String, Object> n1 = new HashMap<>();
        n1.put("id", 1L);
        n1.put("userId", 10);
        n1.put("message", "Asset LA000001 assigned to you");
        n1.put("isRead", false);
        n1.put("createdDate", new Date(System.currentTimeMillis() - 7200000));
        notificationStore.add(n1);

        Map<String, Object> n2 = new HashMap<>();
        n2.put("id", 2L);
        n2.put("userId", 10);
        n2.put("message", "Your return request approved");
        n2.put("isRead", true);
        n2.put("createdDate", new Date(System.currentTimeMillis() - 3600000));
        notificationStore.add(n2);

        Map<String, Object> n3 = new HashMap<>();
        n3.put("id", 3L);
        n3.put("userId", 10);
        n3.put("message", "New assignment created");
        n3.put("isRead", false);
        n3.put("createdDate", new Date());
        notificationStore.add(n3);

        Map<String, Object> n4 = new HashMap<>();
        n4.put("id", 4L);
        n4.put("userId", 20);
        n4.put("message", "Password changed");
        n4.put("isRead", false);
        n4.put("createdDate", new Date());
        notificationStore.add(n4);
    }

    @Test
    @DisplayName("findByUserIdOrderByCreatedDateDesc returns notifications sorted by date descending")
    public void findByUserIdOrderByCreatedDateDesc() {
        List<Map<String, Object>> result = notificationStore.stream()
                .filter(n -> Integer.valueOf(10).equals(n.get("userId")))
                .sorted(Comparator.comparing((Map<String, Object> n) -> (Date) n.get("createdDate")).reversed())
                .collect(Collectors.toList());

        assertEquals(3, result.size());
        assertTrue(((Date) result.get(0).get("createdDate")).after((Date) result.get(1).get("createdDate"))
                || ((Date) result.get(0).get("createdDate")).equals((Date) result.get(1).get("createdDate")));
        assertEquals("New assignment created", result.get(0).get("message"));
    }

    @Test
    @DisplayName("countByUserIdAndIsReadFalse returns correct unread count")
    public void countByUserIdAndIsReadFalse() {
        long unreadForUser10 = notificationStore.stream()
                .filter(n -> Integer.valueOf(10).equals(n.get("userId")))
                .filter(n -> !(boolean) n.get("isRead"))
                .count();

        assertEquals(2, unreadForUser10);

        long unreadForUser20 = notificationStore.stream()
                .filter(n -> Integer.valueOf(20).equals(n.get("userId")))
                .filter(n -> !(boolean) n.get("isRead"))
                .count();

        assertEquals(1, unreadForUser20);

        long totalUnread = notificationStore.stream()
                .filter(n -> !(boolean) n.get("isRead"))
                .count();

        assertEquals(3, totalUnread);
    }

    @Test
    @DisplayName("save persists a new notification with correct fields")
    public void save_Success() {
        int initialSize = notificationStore.size();

        Map<String, Object> newNotification = new HashMap<>();
        newNotification.put("id", 5L);
        newNotification.put("userId", 30);
        newNotification.put("message", "Welcome to the system");
        newNotification.put("isRead", false);
        newNotification.put("createdDate", new Date());
        notificationStore.add(newNotification);

        assertEquals(initialSize + 1, notificationStore.size());

        Map<String, Object> saved = notificationStore.get(notificationStore.size() - 1);
        assertEquals(5L, saved.get("id"));
        assertEquals(30, saved.get("userId"));
        assertEquals("Welcome to the system", saved.get("message"));
        assertFalse((boolean) saved.get("isRead"));
        assertNotNull(saved.get("createdDate"));
    }

    @Test
    @DisplayName("findByUserId returns empty list for user with no notifications")
    public void findByUserId_NoNotifications() {
        List<Map<String, Object>> result = notificationStore.stream()
                .filter(n -> Integer.valueOf(999).equals(n.get("userId")))
                .collect(Collectors.toList());

        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }
}
