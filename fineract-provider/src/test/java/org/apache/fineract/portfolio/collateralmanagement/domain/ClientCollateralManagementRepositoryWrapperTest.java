package org.apache.fineract.portfolio.collateralmanagement.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientCollateralManagementRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientCollateralManagementRepositoryWrapper obj = new ClientCollateralManagementRepositoryWrapper(null, null, null);
        assertNotNull(obj);
        obj.getCollateralsPerClient();
        obj.getClientCollateralData();
        obj.getCollateral();
    }
}