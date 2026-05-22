package org.apache.fineract.portfolio.loanaccount.domain.transactionprocessor.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressiveTransactionCtxTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProgressiveTransactionCtx obj = new ProgressiveTransactionCtx(null, new java.util.ArrayList<>(), new java.util.HashSet<>(), null, null, null, new java.util.ArrayList<>());
        assertNotNull(obj);
        obj.getProcessedLoanCharges();
        obj.isLoanChargeProcessed();
    }
}