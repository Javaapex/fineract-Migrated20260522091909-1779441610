package org.apache.fineract.portfolio.loanaccount.domain.transactionprocessor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransactionCtxTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TransactionCtx obj = new TransactionCtx();
        assertNotNull(obj);
    }
}