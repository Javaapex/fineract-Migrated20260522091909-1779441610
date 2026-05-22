package org.apache.fineract.infrastructure.core.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformEmailSendExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PlatformEmailSendException obj = new PlatformEmailSendException(null);
        assertNotNull(obj);
    }
}