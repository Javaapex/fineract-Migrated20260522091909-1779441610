package org.apache.fineract.portfolio.tax.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeTaxApplicationServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ChargeTaxApplicationServiceImpl obj = new ChargeTaxApplicationServiceImpl();
        assertNotNull(obj);
    }
}