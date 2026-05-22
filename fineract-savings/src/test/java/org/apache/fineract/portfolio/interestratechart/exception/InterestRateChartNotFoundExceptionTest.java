package org.apache.fineract.portfolio.interestratechart.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRateChartNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InterestRateChartNotFoundException obj = new InterestRateChartNotFoundException(null);
        assertNotNull(obj);
    }
}