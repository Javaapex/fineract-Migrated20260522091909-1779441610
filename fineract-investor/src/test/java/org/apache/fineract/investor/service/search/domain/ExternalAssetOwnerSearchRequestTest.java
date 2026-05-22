package org.apache.fineract.investor.service.search.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerSearchRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalAssetOwnerSearchRequest obj = new ExternalAssetOwnerSearchRequest();
        assertNotNull(obj);
    }
}