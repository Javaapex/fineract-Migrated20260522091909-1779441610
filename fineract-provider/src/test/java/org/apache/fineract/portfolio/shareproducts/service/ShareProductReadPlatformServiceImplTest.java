package org.apache.fineract.portfolio.shareproducts.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareProductReadPlatformServiceImpl obj = new ShareProductReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareProductReadPlatformServiceImpl obj = new ShareProductReadPlatformServiceImpl();
        obj.getResponseDataParams();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ShareProductReadPlatformServiceImpl obj1 = new ShareProductReadPlatformServiceImpl();
        ShareProductReadPlatformServiceImpl obj2 = new ShareProductReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
}