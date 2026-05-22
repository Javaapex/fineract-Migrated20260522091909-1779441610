package org.apache.fineract.investor.service.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerSearchServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalAssetOwnerSearchService obj = new ExternalAssetOwnerSearchService();
        assertNotNull(obj);
    }
}