package org.apache.fineract.portfolio.collateralmanagement.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCollateralManagementNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanCollateralManagementNotFoundException obj = new LoanCollateralManagementNotFoundException(null);
        assertNotNull(obj);
    }
}