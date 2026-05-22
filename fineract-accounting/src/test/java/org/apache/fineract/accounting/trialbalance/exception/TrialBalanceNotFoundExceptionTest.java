package org.apache.fineract.accounting.trialbalance.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TrialBalanceNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TrialBalanceNotFoundException obj = new TrialBalanceNotFoundException(null, null);
        assertNotNull(obj);
    }
}