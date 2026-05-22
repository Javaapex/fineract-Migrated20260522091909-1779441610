package org.apache.fineract.notification.eventandlistener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationEventListenerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NotificationEventListener obj = new NotificationEventListener();
        assertNotNull(obj);
    }
}