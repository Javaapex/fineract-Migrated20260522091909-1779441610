package org.apache.fineract.portfolio.loanorigination.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanNotInSubmittedStatusExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanNotInSubmittedStatusException obj = new LoanNotInSubmittedStatusException(1L, "test");
        assertNotNull(obj);
    }
}