package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AllocationTypeTest {

    @Test
    @DisplayName("Test AllocationType enum values")
    void testValues() throws Exception {
        AllocationType[] vals = AllocationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AllocationType v : vals) {
            assertEquals(v, AllocationType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (AllocationType v : AllocationType.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }
}