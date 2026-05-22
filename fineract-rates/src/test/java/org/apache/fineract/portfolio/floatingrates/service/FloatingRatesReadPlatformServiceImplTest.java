package org.apache.fineract.portfolio.floatingrates.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRatesReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FloatingRatesReadPlatformServiceImpl obj = new FloatingRatesReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}