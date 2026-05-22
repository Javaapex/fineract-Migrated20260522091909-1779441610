package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FutureInstallmentAllocationRuleTest {

    @Test
    @DisplayName("Test FutureInstallmentAllocationRule enum values")
    void testValues() throws Exception {
        FutureInstallmentAllocationRule[] vals = FutureInstallmentAllocationRule.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (FutureInstallmentAllocationRule v : vals) {
            assertEquals(v, FutureInstallmentAllocationRule.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (FutureInstallmentAllocationRule v : FutureInstallmentAllocationRule.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }
}