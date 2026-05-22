package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOfficerAssignmentDateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanOfficerAssignmentDateException obj = new LoanOfficerAssignmentDateException(null, null, null);
        assertNotNull(obj);
    }
}