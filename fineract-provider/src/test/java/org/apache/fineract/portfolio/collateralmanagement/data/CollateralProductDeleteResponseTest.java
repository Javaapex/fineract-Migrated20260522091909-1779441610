package org.apache.fineract.portfolio.collateralmanagement.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralProductDeleteResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CollateralProductDeleteResponse obj = new CollateralProductDeleteResponse();
        assertNotNull(obj);
    }
}