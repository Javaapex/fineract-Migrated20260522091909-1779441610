package org.apache.fineract.portfolio.loanproduct.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanProductNotFoundException obj = new LoanProductNotFoundException(null);
        assertNotNull(obj);
    }
}