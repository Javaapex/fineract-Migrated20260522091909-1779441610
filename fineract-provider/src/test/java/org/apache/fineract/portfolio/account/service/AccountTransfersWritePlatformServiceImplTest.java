package org.apache.fineract.portfolio.account.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransfersWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountTransfersWritePlatformServiceImpl obj = new AccountTransfersWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}