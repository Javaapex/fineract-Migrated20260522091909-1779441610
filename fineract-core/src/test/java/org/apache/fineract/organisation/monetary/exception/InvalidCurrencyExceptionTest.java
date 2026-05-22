package org.apache.fineract.organisation.monetary.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidCurrencyExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidCurrencyException obj = new InvalidCurrencyException(null, null, null, null);
        assertNotNull(obj);
    }
}