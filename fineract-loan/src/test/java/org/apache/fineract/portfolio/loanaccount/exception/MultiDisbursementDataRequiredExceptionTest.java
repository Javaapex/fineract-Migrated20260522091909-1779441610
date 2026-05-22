package org.apache.fineract.portfolio.loanaccount.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MultiDisbursementDataRequiredExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MultiDisbursementDataRequiredException obj = new MultiDisbursementDataRequiredException(null, null, null);
        assertNotNull(obj);
    }
}