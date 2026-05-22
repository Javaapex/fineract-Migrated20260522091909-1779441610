package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingProcessorForSavingsFactoryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingProcessorForSavingsFactory obj = new AccountingProcessorForSavingsFactory();
        assertNotNull(obj);
    }
}