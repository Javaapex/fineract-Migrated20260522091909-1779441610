package org.apache.fineract.portfolio.common.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DaysInYearCustomStrategyTypeTest {

    @Test
    @DisplayName("Test DaysInYearCustomStrategyType enum values")
    void testValues() throws Exception {
        DaysInYearCustomStrategyType[] vals = DaysInYearCustomStrategyType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DaysInYearCustomStrategyType v : vals) {
            assertEquals(v, DaysInYearCustomStrategyType.valueOf(v.name()));
        }
    }
}