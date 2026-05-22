package org.apache.fineract.portfolio.loanorigination.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorDuplicateExternalIdExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanOriginatorDuplicateExternalIdException obj = new LoanOriginatorDuplicateExternalIdException("test");
        assertNotNull(obj);
    }
}