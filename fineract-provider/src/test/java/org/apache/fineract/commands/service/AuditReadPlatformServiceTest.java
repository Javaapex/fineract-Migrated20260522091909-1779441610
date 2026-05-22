package org.apache.fineract.commands.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuditReadPlatformServiceTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(AuditReadPlatformService.class);
    }
}