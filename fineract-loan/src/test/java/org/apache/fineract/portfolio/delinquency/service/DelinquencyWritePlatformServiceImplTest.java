package org.apache.fineract.portfolio.delinquency.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyWritePlatformServiceImpl obj = new DelinquencyWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}