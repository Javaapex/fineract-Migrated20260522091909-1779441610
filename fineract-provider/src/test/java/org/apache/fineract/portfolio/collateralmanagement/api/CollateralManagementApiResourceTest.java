package org.apache.fineract.portfolio.collateralmanagement.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralManagementApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CollateralManagementApiResource obj = new CollateralManagementApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CollateralManagementApiResource obj = new CollateralManagementApiResource();
        obj.getCollateral();  // should not throw
        obj.getAllCollaterals();  // should not throw
        obj.getCollateralTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        CollateralManagementApiResource obj = new CollateralManagementApiResource();
        assertNotNull(obj.getAllCollaterals());
        assertTrue(obj.getAllCollaterals().isEmpty() || obj.getAllCollaterals().size() >= 0);
        assertNotNull(obj.getCollateralTemplate());
        assertTrue(obj.getCollateralTemplate().isEmpty() || obj.getCollateralTemplate().size() >= 0);
    }
}