package org.apache.fineract.portfolio.collateralmanagement.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralManagementWriteServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientCollateralManagementWriteServiceImpl obj = new ClientCollateralManagementWriteServiceImpl();
        assertNotNull(obj);
    }
}