package org.apache.fineract.investor.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerHelperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalAssetOwnerHelper obj = new ExternalAssetOwnerHelper();
        assertNotNull(obj);
    }
}