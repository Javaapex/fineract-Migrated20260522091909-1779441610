package org.apache.fineract.portfolio.loanaccount.loanschedule.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MultiDisbursementEmiAmountExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MultiDisbursementEmiAmountException obj = new MultiDisbursementEmiAmountException(null, null);
        assertNotNull(obj);
    }
}