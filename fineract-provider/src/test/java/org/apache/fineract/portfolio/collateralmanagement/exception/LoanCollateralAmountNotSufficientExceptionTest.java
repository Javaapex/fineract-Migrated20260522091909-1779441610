package org.apache.fineract.portfolio.collateralmanagement.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCollateralAmountNotSufficientExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanCollateralAmountNotSufficientException obj = new LoanCollateralAmountNotSufficientException(null);
        assertNotNull(obj);
    }
}