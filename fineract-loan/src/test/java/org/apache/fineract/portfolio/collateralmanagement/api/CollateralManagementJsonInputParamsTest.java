package org.apache.fineract.portfolio.collateralmanagement.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralManagementJsonInputParamsTest {

    @Test
    @DisplayName("Test CollateralManagementJsonInputParams enum values")
    void testValues() throws Exception {
        CollateralManagementJsonInputParams[] vals = CollateralManagementJsonInputParams.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CollateralManagementJsonInputParams v : vals) {
            assertEquals(v, CollateralManagementJsonInputParams.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (CollateralManagementJsonInputParams v : CollateralManagementJsonInputParams.values()) {
            assertNotNull(v.toString());
        }
    }
}