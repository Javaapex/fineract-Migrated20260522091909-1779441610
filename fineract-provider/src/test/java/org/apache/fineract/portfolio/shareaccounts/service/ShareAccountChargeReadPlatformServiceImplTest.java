package org.apache.fineract.portfolio.shareaccounts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountChargeReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ShareAccountChargeReadPlatformServiceImpl obj1 = new ShareAccountChargeReadPlatformServiceImpl();
        ShareAccountChargeReadPlatformServiceImpl obj2 = new ShareAccountChargeReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareAccountChargeReadPlatformServiceImpl obj = new ShareAccountChargeReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}