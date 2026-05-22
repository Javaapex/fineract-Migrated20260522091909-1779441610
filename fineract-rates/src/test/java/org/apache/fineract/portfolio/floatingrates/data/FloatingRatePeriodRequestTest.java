package org.apache.fineract.portfolio.floatingrates.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRatePeriodRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FloatingRatePeriodRequest obj = new FloatingRatePeriodRequest();
        assertNotNull(obj);
    }
}