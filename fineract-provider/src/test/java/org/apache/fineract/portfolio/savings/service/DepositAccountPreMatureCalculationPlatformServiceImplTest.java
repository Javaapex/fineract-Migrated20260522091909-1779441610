package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountPreMatureCalculationPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DepositAccountPreMatureCalculationPlatformServiceImpl obj = new DepositAccountPreMatureCalculationPlatformServiceImpl();
        assertNotNull(obj);
    }
}