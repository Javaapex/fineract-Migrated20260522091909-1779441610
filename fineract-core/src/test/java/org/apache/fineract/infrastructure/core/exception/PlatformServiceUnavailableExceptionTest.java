package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformServiceUnavailableExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PlatformServiceUnavailableException obj = new PlatformServiceUnavailableException("test", "test", null);
        assertNotNull(obj);
    }
}