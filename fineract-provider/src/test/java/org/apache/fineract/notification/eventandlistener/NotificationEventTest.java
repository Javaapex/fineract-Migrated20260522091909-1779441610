package org.apache.fineract.notification.eventandlistener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        NotificationEvent obj = new NotificationEvent(null, null, null);
        assertNotNull(obj);
        obj.getNotificationData();
    }
}