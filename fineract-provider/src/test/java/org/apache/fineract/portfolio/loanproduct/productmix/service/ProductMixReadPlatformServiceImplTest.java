package org.apache.fineract.portfolio.loanproduct.productmix.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProductMixReadPlatformServiceImpl obj = new ProductMixReadPlatformServiceImpl(null, null, null);
        assertNotNull(obj);
    }
}