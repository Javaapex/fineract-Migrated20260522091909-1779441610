package org.apache.fineract.portfolio.collateralmanagement.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralManagementDomainTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralManagementDomain obj = new CollateralManagementDomain();
        assertNotNull(obj);
    }
}