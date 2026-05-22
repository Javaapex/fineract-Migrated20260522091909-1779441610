package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MinDaysBetweenDisbursalAndFirstRepaymentViolationExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MinDaysBetweenDisbursalAndFirstRepaymentViolationException obj = new MinDaysBetweenDisbursalAndFirstRepaymentViolationException(null, null, 1);
        assertNotNull(obj);
    }
}