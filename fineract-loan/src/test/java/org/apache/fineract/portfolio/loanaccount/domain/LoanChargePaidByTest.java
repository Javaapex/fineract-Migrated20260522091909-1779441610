package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargePaidByTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanChargePaidBy obj = new LoanChargePaidBy();
        assertNotNull(obj);
        obj.setAmount(null);
        assertEquals(null, obj.getAmount());
        obj.setInstallmentNumber(1);
        assertEquals(1, obj.getInstallmentNumber());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanChargePaidBy obj = new LoanChargePaidBy();
        obj.getLoanTransaction();  // should not throw
        obj.getLoanCharge();  // should not throw
    }
}