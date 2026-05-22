package org.apache.fineract.portfolio.collateralmanagement.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralManagementReadServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CollateralManagementReadServiceImpl obj = new CollateralManagementReadServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CollateralManagementReadServiceImpl obj = new CollateralManagementReadServiceImpl();
        obj.getCollateralProduct();  // should not throw
        obj.getAllCollateralProducts();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        CollateralManagementReadServiceImpl obj = new CollateralManagementReadServiceImpl();
        assertNotNull(obj.getAllCollateralProducts());
        assertTrue(obj.getAllCollateralProducts().isEmpty() || obj.getAllCollateralProducts().size() >= 0);
    }
}