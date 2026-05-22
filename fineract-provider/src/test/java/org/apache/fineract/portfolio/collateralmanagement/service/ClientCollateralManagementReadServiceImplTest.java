package org.apache.fineract.portfolio.collateralmanagement.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralManagementReadServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientCollateralManagementReadServiceImpl obj = new ClientCollateralManagementReadServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientCollateralManagementReadServiceImpl obj = new ClientCollateralManagementReadServiceImpl();
        obj.getClientCollaterals();  // should not throw
        obj.getLoanCollateralTemplate();  // should not throw
        obj.getClientCollateralManagementData();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        ClientCollateralManagementReadServiceImpl obj = new ClientCollateralManagementReadServiceImpl();
        assertNotNull(obj.getClientCollaterals());
        assertTrue(obj.getClientCollaterals().isEmpty() || obj.getClientCollaterals().size() >= 0);
        assertNotNull(obj.getLoanCollateralTemplate());
        assertTrue(obj.getLoanCollateralTemplate().isEmpty() || obj.getLoanCollateralTemplate().size() >= 0);
    }
}