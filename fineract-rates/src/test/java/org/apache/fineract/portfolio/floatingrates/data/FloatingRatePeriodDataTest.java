package org.apache.fineract.portfolio.floatingrates.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRatePeriodDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FloatingRatePeriodData obj = new FloatingRatePeriodData(1L, null, java.math.BigDecimal.ONE, true, true, "test", null, "test", null);
        assertNotNull(obj);
        obj.getFromDateAsLocalDate();
        obj.hashCode();
    }
}