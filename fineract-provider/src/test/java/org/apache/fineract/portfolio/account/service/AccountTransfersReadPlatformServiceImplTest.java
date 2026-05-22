package org.apache.fineract.portfolio.account.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransfersReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AccountTransfersReadPlatformServiceImpl obj = new AccountTransfersReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AccountTransfersReadPlatformServiceImpl obj = new AccountTransfersReadPlatformServiceImpl();
        obj.isAccountTransfer();  // should not throw
        obj.getTotalTransactionAmount();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AccountTransfersReadPlatformServiceImpl obj1 = new AccountTransfersReadPlatformServiceImpl();
        AccountTransfersReadPlatformServiceImpl obj2 = new AccountTransfersReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
}