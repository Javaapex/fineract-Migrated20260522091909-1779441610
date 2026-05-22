package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MultiDisbursementDataNotAllowedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MultiDisbursementDataNotAllowedException obj = new MultiDisbursementDataNotAllowedException(null, null, null);
        assertNotNull(obj);
    }
}