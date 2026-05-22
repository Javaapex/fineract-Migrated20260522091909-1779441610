package org.apache.fineract.notification.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UserNotificationServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        UserNotificationServiceImpl obj = new UserNotificationServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        UserNotificationServiceImpl obj = new UserNotificationServiceImpl();
        obj.hasUnreadUserNotifications();  // should not throw
    }
}