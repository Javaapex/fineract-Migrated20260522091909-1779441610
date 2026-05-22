package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccrualBasedAccountingProcessorForLoanTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccrualBasedAccountingProcessorForLoan obj = new AccrualBasedAccountingProcessorForLoan();
        assertNotNull(obj);
    }
}