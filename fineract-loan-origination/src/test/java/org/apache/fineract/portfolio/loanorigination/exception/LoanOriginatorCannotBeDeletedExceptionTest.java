package org.apache.fineract.portfolio.loanorigination.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorCannotBeDeletedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanOriginatorCannotBeDeletedException obj = new LoanOriginatorCannotBeDeletedException(1L);
        assertNotNull(obj);
    }
}