package org.apache.fineract.portfolio.collateralmanagement.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralManagementWriteServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralManagementWriteServiceImpl obj = new CollateralManagementWriteServiceImpl();
        assertNotNull(obj);
    }
}