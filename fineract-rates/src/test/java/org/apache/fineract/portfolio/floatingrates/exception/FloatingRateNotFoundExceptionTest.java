package org.apache.fineract.portfolio.floatingrates.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRateNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FloatingRateNotFoundException obj = new FloatingRateNotFoundException(null);
        assertNotNull(obj);
    }
}