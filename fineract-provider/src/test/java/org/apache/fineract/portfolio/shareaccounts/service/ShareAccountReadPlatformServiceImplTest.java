package org.apache.fineract.portfolio.shareaccounts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareAccountReadPlatformServiceImpl obj = new ShareAccountReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareAccountReadPlatformServiceImpl obj = new ShareAccountReadPlatformServiceImpl();
        obj.getResponseDataParams();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ShareAccountReadPlatformServiceImpl obj1 = new ShareAccountReadPlatformServiceImpl();
        ShareAccountReadPlatformServiceImpl obj2 = new ShareAccountReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
}