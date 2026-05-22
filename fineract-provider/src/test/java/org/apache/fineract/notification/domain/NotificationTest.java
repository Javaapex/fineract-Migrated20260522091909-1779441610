package org.apache.fineract.notification.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        Notification obj = new Notification();
        assertNotNull(obj);
    }
}