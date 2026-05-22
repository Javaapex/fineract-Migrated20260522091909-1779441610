package org.apache.fineract.organisation.monetary.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CurrencyNotFoundException obj = new CurrencyNotFoundException(null);
        assertNotNull(obj);
    }
}