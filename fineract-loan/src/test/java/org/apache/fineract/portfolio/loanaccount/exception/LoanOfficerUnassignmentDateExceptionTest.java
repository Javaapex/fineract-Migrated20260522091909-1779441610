package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOfficerUnassignmentDateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanOfficerUnassignmentDateException obj = new LoanOfficerUnassignmentDateException(null, null, null);
        assertNotNull(obj);
    }
}