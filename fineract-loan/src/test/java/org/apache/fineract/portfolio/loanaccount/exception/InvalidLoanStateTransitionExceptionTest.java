package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidLoanStateTransitionExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidLoanStateTransitionException obj = new InvalidLoanStateTransitionException(null, null, null, null);
        assertNotNull(obj);
    }
}