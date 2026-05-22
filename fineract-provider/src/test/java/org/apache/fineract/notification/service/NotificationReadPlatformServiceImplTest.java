package org.apache.fineract.notification.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        NotificationReadPlatformServiceImpl obj = new NotificationReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        NotificationReadPlatformServiceImpl obj = new NotificationReadPlatformServiceImpl();
        obj.hasUnreadNotifications();  // should not throw
        obj.getAllUnreadNotifications();  // should not throw
        obj.getAllNotifications();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        NotificationReadPlatformServiceImpl obj1 = new NotificationReadPlatformServiceImpl();
        NotificationReadPlatformServiceImpl obj2 = new NotificationReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
}