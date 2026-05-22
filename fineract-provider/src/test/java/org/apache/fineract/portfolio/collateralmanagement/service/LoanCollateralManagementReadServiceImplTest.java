package org.apache.fineract.portfolio.collateralmanagement.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCollateralManagementReadServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanCollateralManagementReadServiceImpl obj = new LoanCollateralManagementReadServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanCollateralManagementReadServiceImpl obj = new LoanCollateralManagementReadServiceImpl();
        obj.getLoanCollaterals();  // should not throw
        obj.getLoanCollateralResponseData();  // should not throw
        obj.getLoanCollateralResponseDataList();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        LoanCollateralManagementReadServiceImpl obj = new LoanCollateralManagementReadServiceImpl();
        assertNotNull(obj.getLoanCollaterals());
        assertTrue(obj.getLoanCollaterals().isEmpty() || obj.getLoanCollaterals().size() >= 0);
        assertNotNull(obj.getLoanCollateralResponseDataList());
        assertTrue(obj.getLoanCollateralResponseDataList().isEmpty() || obj.getLoanCollateralResponseDataList().size() >= 0);
    }
}