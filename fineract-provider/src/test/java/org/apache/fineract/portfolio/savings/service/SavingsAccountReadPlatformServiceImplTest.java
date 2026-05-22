package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountReadPlatformServiceImpl obj = new SavingsAccountReadPlatformServiceImpl(null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.isAccountBelongsToClient();
        obj.getAccountsIdsByStatusPaged();
    }
}