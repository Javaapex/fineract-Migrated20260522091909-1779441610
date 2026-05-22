package org.apache.fineract.portfolio.delinquency.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyRangeNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DelinquencyRangeNotFoundException obj = new DelinquencyRangeNotFoundException("test", "test", null);
        assertNotNull(obj);
    }
}