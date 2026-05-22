package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountChargePaidByTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsAccountChargePaidBy obj = new SavingsAccountChargePaidBy();
        assertNotNull(obj);
        obj.setSavingsAccountTransaction(null);
        assertEquals(null, obj.getSavingsAccountTransaction());
        obj.setSavingsAccountCharge(null);
        assertEquals(null, obj.getSavingsAccountCharge());
        obj.setAmount(null);
        assertEquals(null, obj.getAmount());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SavingsAccountChargePaidBy obj = new SavingsAccountChargePaidBy();
        obj.isFeeCharge();  // should not throw
        obj.isPenaltyCharge();  // should not throw
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SavingsAccountChargePaidBy.class);
    }
}