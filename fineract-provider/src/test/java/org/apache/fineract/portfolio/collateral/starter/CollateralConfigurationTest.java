package org.apache.fineract.portfolio.collateral.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralConfiguration obj = new CollateralConfiguration();
        assertNotNull(obj);
    }
}