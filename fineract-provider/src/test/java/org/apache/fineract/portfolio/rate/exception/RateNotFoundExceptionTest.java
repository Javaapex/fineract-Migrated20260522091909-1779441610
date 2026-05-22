package org.apache.fineract.portfolio.rate.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RateNotFoundException obj = new RateNotFoundException(null);
        assertNotNull(obj);
    }
}