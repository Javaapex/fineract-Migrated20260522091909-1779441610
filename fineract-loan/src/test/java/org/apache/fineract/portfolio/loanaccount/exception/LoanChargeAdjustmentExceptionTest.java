package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeAdjustmentExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanChargeAdjustmentException obj = new LoanChargeAdjustmentException(null, null, null);
        assertNotNull(obj);
    }
}