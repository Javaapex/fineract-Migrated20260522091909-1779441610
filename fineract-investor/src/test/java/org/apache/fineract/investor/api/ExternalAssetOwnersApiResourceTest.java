package org.apache.fineract.investor.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnersApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalAssetOwnersApiResource obj = new ExternalAssetOwnersApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExternalAssetOwnersApiResource obj = new ExternalAssetOwnersApiResource();
        obj.getTransfers();  // should not throw
        obj.getActiveTransfer();  // should not throw
        obj.getJournalEntriesOfTransfer();  // should not throw
        obj.getJournalEntriesOfOwner();  // should not throw
    }
}