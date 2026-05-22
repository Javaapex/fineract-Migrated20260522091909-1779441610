package org.apache.fineract.portfolio.collateralmanagement.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralManagementRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollateralManagementRepositoryWrapper obj = new CollateralManagementRepositoryWrapper(null);
        assertNotNull(obj);
        obj.getCollateral();
        obj.getAllCollaterals();
    }
}