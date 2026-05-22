package org.apache.fineract.portfolio.collateral.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralAssemblerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralAssembler obj = new CollateralAssembler();
        assertNotNull(obj);
    }
}