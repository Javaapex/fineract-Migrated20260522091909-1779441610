package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransactionProccessingResultTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TransactionProccessingResult obj = new TransactionProccessingResult(null, null);
        assertNotNull(obj);
        obj.getOverPaymentAmount();
        obj.isOverPayment();
    }
}