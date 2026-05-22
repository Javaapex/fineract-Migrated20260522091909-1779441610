package org.apache.fineract.portfolio.workingcapitalloan.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanEventTest {

    @Test
    @DisplayName("Test WorkingCapitalLoanEvent enum values")
    void testValues() throws Exception {
        WorkingCapitalLoanEvent[] vals = WorkingCapitalLoanEvent.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (WorkingCapitalLoanEvent v : vals) {
            assertEquals(v, WorkingCapitalLoanEvent.valueOf(v.name()));
        }
    }
}