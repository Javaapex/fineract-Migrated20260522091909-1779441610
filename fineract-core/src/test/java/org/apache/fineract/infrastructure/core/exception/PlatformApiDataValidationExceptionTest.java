package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformApiDataValidationExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PlatformApiDataValidationException obj = new PlatformApiDataValidationException(new java.util.ArrayList<>());
        assertNotNull(obj);
        obj.getErrors();
    }
}