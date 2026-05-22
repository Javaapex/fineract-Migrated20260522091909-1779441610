package org.apache.fineract.portfolio.delinquency.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyRangeInvalidAgesExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DelinquencyRangeInvalidAgesException obj = new DelinquencyRangeInvalidAgesException(null, null);
        assertNotNull(obj);
    }
}