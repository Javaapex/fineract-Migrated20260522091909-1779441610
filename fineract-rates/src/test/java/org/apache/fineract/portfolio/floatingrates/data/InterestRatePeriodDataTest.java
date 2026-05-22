package org.apache.fineract.portfolio.floatingrates.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRatePeriodDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InterestRatePeriodData obj = new InterestRatePeriodData(null, java.math.BigDecimal.ONE, true, null, java.math.BigDecimal.ONE);
        assertNotNull(obj);
        obj.isDifferentialToBLR();
        obj.isIsDifferentialToBLR();
    }
}