package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnsupportedParameterExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UnsupportedParameterException obj = new UnsupportedParameterException(null);
        assertNotNull(obj);
        obj.getUnsupportedParameters();
    }
}