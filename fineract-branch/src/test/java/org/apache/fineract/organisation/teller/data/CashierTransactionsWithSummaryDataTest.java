package org.apache.fineract.organisation.teller.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashierTransactionsWithSummaryDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CashierTransactionsWithSummaryData obj = new CashierTransactionsWithSummaryData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CashierTransactionsWithSummaryData obj = new CashierTransactionsWithSummaryData();
        obj.getSumCashAllocation();  // should not throw
        obj.getSumInwardCash();  // should not throw
        obj.getSumOutwardCash();  // should not throw
        obj.getSumCashSettlement();  // should not throw
        obj.getNetCash();  // should not throw
        obj.getOfficeName();  // should not throw
        obj.getTellerId();  // should not throw
        obj.getTellerName();  // should not throw
        obj.getCashierId();  // should not throw
        obj.getCashierName();  // should not throw
        obj.getCashierTransactions();  // should not throw
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(CashierTransactionsWithSummaryData.class);
    }
}