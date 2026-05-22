package org.apache.fineract.investor.domain.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchedExternalAssetOwnerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SearchedExternalAssetOwner obj = new SearchedExternalAssetOwner();
        assertNotNull(obj);
    }
}