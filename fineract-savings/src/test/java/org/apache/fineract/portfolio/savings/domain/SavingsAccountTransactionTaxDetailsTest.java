package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionTaxDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsAccountTransactionTaxDetails obj = new SavingsAccountTransactionTaxDetails();
        assertNotNull(obj);
        obj.setSavingsAccountTransaction(null);
        assertEquals(null, obj.getSavingsAccountTransaction());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SavingsAccountTransactionTaxDetails obj = new SavingsAccountTransactionTaxDetails();
        obj.getTaxComponent();  // should not throw
        obj.getAmount();  // should not throw
    }
}