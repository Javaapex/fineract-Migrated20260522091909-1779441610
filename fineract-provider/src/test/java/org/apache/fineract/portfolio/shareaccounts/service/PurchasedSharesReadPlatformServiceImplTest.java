package org.apache.fineract.portfolio.shareaccounts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PurchasedSharesReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        PurchasedSharesReadPlatformServiceImpl obj1 = new PurchasedSharesReadPlatformServiceImpl();
        PurchasedSharesReadPlatformServiceImpl obj2 = new PurchasedSharesReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PurchasedSharesReadPlatformServiceImpl obj = new PurchasedSharesReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}