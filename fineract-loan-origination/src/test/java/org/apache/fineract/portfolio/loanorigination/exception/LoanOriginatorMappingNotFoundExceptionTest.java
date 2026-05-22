package org.apache.fineract.portfolio.loanorigination.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorMappingNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanOriginatorMappingNotFoundException obj = new LoanOriginatorMappingNotFoundException(1L, 1L);
        assertNotNull(obj);
    }
}