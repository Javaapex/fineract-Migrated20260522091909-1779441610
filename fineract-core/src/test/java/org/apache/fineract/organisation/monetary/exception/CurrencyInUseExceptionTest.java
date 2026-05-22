package org.apache.fineract.organisation.monetary.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyInUseExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CurrencyInUseException obj = new CurrencyInUseException(null);
        assertNotNull(obj);
    }
}