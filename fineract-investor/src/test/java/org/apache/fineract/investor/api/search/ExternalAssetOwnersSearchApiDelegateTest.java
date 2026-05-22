package org.apache.fineract.investor.api.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnersSearchApiDelegateTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalAssetOwnersSearchApiDelegate obj = new ExternalAssetOwnersSearchApiDelegate();
        assertNotNull(obj);
    }
}