package org.apache.fineract.portfolio.fund.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FundReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FundReadPlatformServiceImpl obj = new FundReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}