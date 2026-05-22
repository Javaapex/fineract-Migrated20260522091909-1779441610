package org.apache.fineract.infrastructure.jobs.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBApiFilterTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanCOBApiFilter obj = new WorkingCapitalLoanCOBApiFilter(null);
        assertNotNull(obj);
    }
}