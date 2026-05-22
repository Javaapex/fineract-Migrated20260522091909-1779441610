package org.apache.fineract.portfolio.tax.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxWritePlatformServiceImpl obj = new TaxWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}