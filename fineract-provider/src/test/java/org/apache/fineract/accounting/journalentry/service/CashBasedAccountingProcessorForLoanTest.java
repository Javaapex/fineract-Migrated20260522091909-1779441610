package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashBasedAccountingProcessorForLoanTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CashBasedAccountingProcessorForLoan obj = new CashBasedAccountingProcessorForLoan();
        assertNotNull(obj);
    }
}