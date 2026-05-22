package org.apache.fineract.portfolio.shareproducts.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductsConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareProductsConfiguration obj = new ShareProductsConfiguration();
        assertNotNull(obj);
    }
}