package org.apache.fineract.notification.cache;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CacheNotificationResponseHeaderTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CacheNotificationResponseHeader obj = new CacheNotificationResponseHeader();
        assertNotNull(obj);
        obj.setHasNotifications(true);
        obj.setLastFetch(1L);
        assertEquals(1L, obj.getLastFetch());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CacheNotificationResponseHeader obj = new CacheNotificationResponseHeader();
        obj.hasNotifications();  // should not throw
    }
}