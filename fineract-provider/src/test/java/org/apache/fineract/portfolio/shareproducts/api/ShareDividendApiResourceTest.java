package org.apache.fineract.portfolio.shareproducts.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareDividendApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareDividendApiResource obj = new ShareDividendApiResource();
        assertNotNull(obj);
    }
}