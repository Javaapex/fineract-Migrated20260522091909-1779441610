package org.apache.fineract.portfolio.floatingrates.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRateWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FloatingRateWritePlatformServiceImpl obj = new FloatingRateWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}