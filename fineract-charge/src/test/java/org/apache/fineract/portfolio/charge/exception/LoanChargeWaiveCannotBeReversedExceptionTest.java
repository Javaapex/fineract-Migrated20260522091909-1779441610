package org.apache.fineract.portfolio.charge.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeWaiveCannotBeReversedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanChargeWaiveCannotBeReversedException obj = new LoanChargeWaiveCannotBeReversedException(null, null);
        assertNotNull(obj);
    }
}