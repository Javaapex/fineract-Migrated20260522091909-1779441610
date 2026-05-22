package org.apache.fineract.investor.domain.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchingExternalAssetOwnerRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SearchingExternalAssetOwnerRepositoryImpl obj = new SearchingExternalAssetOwnerRepositoryImpl();
        assertNotNull(obj);
    }
}