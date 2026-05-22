package org.apache.fineract.investor.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerJournalEntryServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalAssetOwnerJournalEntryServiceImpl obj = new ExternalAssetOwnerJournalEntryServiceImpl();
        assertNotNull(obj);
    }
}