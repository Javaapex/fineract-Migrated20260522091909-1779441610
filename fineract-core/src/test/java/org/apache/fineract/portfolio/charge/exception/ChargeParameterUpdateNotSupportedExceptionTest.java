package org.apache.fineract.portfolio.charge.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeParameterUpdateNotSupportedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChargeParameterUpdateNotSupportedException obj = new ChargeParameterUpdateNotSupportedException(null, null, null);
        assertNotNull(obj);
    }
}