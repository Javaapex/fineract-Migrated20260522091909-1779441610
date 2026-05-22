package org.apache.fineract.notification.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MessagingConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MessagingConfiguration obj = new MessagingConfiguration();
        assertNotNull(obj);
    }
}