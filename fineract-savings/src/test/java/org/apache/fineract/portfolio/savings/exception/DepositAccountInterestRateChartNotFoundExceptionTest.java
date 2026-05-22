package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountInterestRateChartNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DepositAccountInterestRateChartNotFoundException obj = new DepositAccountInterestRateChartNotFoundException(null);
        assertNotNull(obj);
    }
}