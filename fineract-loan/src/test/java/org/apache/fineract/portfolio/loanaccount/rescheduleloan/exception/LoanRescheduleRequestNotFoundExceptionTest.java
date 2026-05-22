package org.apache.fineract.portfolio.loanaccount.rescheduleloan.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleRequestNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanRescheduleRequestNotFoundException obj = new LoanRescheduleRequestNotFoundException(null);
        assertNotNull(obj);
    }
}