package org.apache.fineract.notification.eventandlistener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ActiveMQNotificationEventPublisherTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ActiveMQNotificationEventPublisher obj = new ActiveMQNotificationEventPublisher();
        assertNotNull(obj);
    }
}