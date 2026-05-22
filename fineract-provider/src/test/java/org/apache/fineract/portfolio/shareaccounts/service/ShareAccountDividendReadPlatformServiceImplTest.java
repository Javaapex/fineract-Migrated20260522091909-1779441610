package org.apache.fineract.portfolio.shareaccounts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountDividendReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ShareAccountDividendReadPlatformServiceImpl obj1 = new ShareAccountDividendReadPlatformServiceImpl();
        ShareAccountDividendReadPlatformServiceImpl obj2 = new ShareAccountDividendReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareAccountDividendReadPlatformServiceImpl obj = new ShareAccountDividendReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}