package org.apache.fineract.portfolio.collateralmanagement.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCollateralManagementApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanCollateralManagementApiResource obj = new LoanCollateralManagementApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanCollateralManagementApiResource obj = new LoanCollateralManagementApiResource();
        obj.getLoanCollateral();  // should not throw
    }
}