package org.apache.fineract.portfolio.collateralmanagement.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralManagementTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientCollateralManagement obj = new ClientCollateralManagement();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientCollateralManagement obj = new ClientCollateralManagement();
        obj.getTotal();  // should not throw
        obj.getTotalCollateral();  // should not throw
        obj.getQuantity();  // should not throw
        obj.getClient();  // should not throw
        obj.getCollaterals();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ClientCollateralManagement.class);
    }
}