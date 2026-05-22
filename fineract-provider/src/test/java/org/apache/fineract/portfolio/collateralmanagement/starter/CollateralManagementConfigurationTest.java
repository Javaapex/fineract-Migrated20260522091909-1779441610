package org.apache.fineract.portfolio.collateralmanagement.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralManagementConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralManagementConfiguration obj = new CollateralManagementConfiguration();
        assertNotNull(obj);
    }
}