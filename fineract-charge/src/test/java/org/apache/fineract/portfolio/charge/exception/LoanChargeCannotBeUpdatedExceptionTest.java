package org.apache.fineract.portfolio.charge.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeCannotBeUpdatedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanChargeCannotBeUpdatedException obj = new LoanChargeCannotBeUpdatedException(null, null);
        assertNotNull(obj);
    }
}