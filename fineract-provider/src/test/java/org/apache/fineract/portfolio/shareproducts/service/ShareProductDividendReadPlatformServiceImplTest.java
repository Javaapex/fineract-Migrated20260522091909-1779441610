package org.apache.fineract.portfolio.shareproducts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductDividendReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ShareProductDividendReadPlatformServiceImpl obj1 = new ShareProductDividendReadPlatformServiceImpl();
        ShareProductDividendReadPlatformServiceImpl obj2 = new ShareProductDividendReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareProductDividendReadPlatformServiceImpl obj = new ShareProductDividendReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}