package org.apache.fineract.notification.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NotificationConfiguration obj = new NotificationConfiguration();
        assertNotNull(obj);
    }
}