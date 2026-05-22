package org.apache.fineract.portfolio.floatingrates.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRateDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FloatingRateDTO obj = new FloatingRateDTO(null, null, null, null);
        assertNotNull(obj);
        obj.isFloatingInterestRate();
        obj.getStartDate();
        obj.getInterestRateDiff();
        obj.getBaseLendingRatePeriods();
    }
}