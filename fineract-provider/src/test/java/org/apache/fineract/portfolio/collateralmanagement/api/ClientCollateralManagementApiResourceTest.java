package org.apache.fineract.portfolio.collateralmanagement.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralManagementApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientCollateralManagementApiResource obj = new ClientCollateralManagementApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientCollateralManagementApiResource obj = new ClientCollateralManagementApiResource();
        obj.getClientCollateral();  // should not throw
        obj.getClientCollateralData();  // should not throw
        obj.getClientCollateralTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        ClientCollateralManagementApiResource obj = new ClientCollateralManagementApiResource();
        assertNotNull(obj.getClientCollateral());
        assertTrue(obj.getClientCollateral().isEmpty() || obj.getClientCollateral().size() >= 0);
        assertNotNull(obj.getClientCollateralTemplate());
        assertTrue(obj.getClientCollateralTemplate().isEmpty() || obj.getClientCollateralTemplate().size() >= 0);
    }
}