package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRepaymentScheduleNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanRepaymentScheduleNotFoundException obj = new LoanRepaymentScheduleNotFoundException(null);
        assertNotNull(obj);
    }
}