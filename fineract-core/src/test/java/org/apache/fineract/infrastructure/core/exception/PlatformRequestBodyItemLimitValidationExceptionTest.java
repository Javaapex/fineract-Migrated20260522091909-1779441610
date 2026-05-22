package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformRequestBodyItemLimitValidationExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PlatformRequestBodyItemLimitValidationException obj = new PlatformRequestBodyItemLimitValidationException("test");
        assertNotNull(obj);
    }
}