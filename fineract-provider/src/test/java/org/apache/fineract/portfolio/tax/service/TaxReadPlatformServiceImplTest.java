package org.apache.fineract.portfolio.tax.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxReadPlatformServiceImpl obj = new TaxReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}