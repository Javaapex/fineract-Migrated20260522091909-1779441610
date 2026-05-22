package org.apache.fineract.portfolio.workingcapitalloanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalPaymentAllocationTypeTest {

    @Test
    @DisplayName("Test WorkingCapitalPaymentAllocationType enum values")
    void testValues() throws Exception {
        WorkingCapitalPaymentAllocationType[] vals = WorkingCapitalPaymentAllocationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (WorkingCapitalPaymentAllocationType v : vals) {
            assertEquals(v, WorkingCapitalPaymentAllocationType.valueOf(v.name()));
        }
    }
}