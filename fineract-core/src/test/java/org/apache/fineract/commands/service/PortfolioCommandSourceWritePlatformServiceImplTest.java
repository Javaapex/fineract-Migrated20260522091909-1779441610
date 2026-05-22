package org.apache.fineract.commands.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PortfolioCommandSourceWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PortfolioCommandSourceWritePlatformServiceImpl obj = new PortfolioCommandSourceWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}