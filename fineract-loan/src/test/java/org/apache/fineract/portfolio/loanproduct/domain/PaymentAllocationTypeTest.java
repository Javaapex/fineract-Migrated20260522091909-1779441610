package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentAllocationTypeTest {

    @Test
    @DisplayName("Test PaymentAllocationType enum values")
    void testValues() throws Exception {
        PaymentAllocationType[] vals = PaymentAllocationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (PaymentAllocationType v : vals) {
            assertEquals(v, PaymentAllocationType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (PaymentAllocationType v : PaymentAllocationType.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }
}