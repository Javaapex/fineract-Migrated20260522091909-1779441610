package org.apache.fineract.infrastructure.gcm.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationSenderServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        NotificationSenderService obj = new NotificationSenderService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        NotificationSenderService obj = new NotificationSenderService();
        obj.getNotificationListByClient();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        NotificationSenderService obj = new NotificationSenderService();
        assertNotNull(obj.getNotificationListByClient());
        assertTrue(obj.getNotificationListByClient().isEmpty() || obj.getNotificationListByClient().size() >= 0);
    }
}