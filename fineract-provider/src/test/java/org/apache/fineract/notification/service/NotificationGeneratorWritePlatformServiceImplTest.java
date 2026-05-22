package org.apache.fineract.notification.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotificationGeneratorWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NotificationGeneratorWritePlatformServiceImpl obj = new NotificationGeneratorWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}