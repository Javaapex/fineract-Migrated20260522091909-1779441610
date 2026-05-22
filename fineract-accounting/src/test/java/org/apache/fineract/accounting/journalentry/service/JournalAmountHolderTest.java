package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalAmountHolderTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JournalAmountHolder obj = new JournalAmountHolder();
        assertNotNull(obj);
    }
}