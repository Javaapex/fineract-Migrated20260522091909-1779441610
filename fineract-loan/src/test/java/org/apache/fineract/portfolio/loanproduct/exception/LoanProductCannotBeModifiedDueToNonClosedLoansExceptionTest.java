package org.apache.fineract.portfolio.loanproduct.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductCannotBeModifiedDueToNonClosedLoansExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanProductCannotBeModifiedDueToNonClosedLoansException obj = new LoanProductCannotBeModifiedDueToNonClosedLoansException(null);
        assertNotNull(obj);
    }
}