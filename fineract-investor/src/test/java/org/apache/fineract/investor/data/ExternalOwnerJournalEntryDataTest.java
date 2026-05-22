package org.apache.fineract.investor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalOwnerJournalEntryDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalOwnerJournalEntryData obj = new ExternalOwnerJournalEntryData();
        assertNotNull(obj);
    }
}