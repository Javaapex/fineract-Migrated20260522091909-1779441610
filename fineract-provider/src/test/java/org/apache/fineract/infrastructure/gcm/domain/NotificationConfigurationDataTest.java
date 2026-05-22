package org.apache.fineract.infrastructure.gcm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationConfigurationDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NotificationConfigurationData obj = new NotificationConfigurationData();
        assertNotNull(obj);
    }
}