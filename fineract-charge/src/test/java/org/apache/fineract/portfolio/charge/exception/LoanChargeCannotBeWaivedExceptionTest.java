package org.apache.fineract.portfolio.charge.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeCannotBeWaivedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanChargeCannotBeWaivedException obj = new LoanChargeCannotBeWaivedException(null, null);
        assertNotNull(obj);
    }
}