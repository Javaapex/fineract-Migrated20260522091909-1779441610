package org.apache.fineract.portfolio.charge.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeDropdownReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ChargeDropdownReadPlatformServiceImpl obj = new ChargeDropdownReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}