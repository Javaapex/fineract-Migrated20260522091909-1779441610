package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountChargeReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountChargeReadPlatformServiceImpl obj = new SavingsAccountChargeReadPlatformServiceImpl(null, null, null, null, null);
        assertNotNull(obj);
    }
}