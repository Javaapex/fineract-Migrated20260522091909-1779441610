package org.apache.fineract.portfolio.account.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PortfolioAccountReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PortfolioAccountReadPlatformServiceImpl obj = new PortfolioAccountReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}