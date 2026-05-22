package org.apache.fineract.portfolio.loanorigination.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorMappingAlreadyExistsExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanOriginatorMappingAlreadyExistsException obj = new LoanOriginatorMappingAlreadyExistsException(1L, 1L);
        assertNotNull(obj);
    }
}