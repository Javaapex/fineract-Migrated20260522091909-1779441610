package org.apache.fineract.portfolio.floatingrates.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRateDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FloatingRateDataValidator obj = new FloatingRateDataValidator(null, null);
        assertNotNull(obj);
    }
}