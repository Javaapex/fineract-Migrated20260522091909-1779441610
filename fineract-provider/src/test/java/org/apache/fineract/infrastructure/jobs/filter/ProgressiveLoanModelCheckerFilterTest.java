package org.apache.fineract.infrastructure.jobs.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressiveLoanModelCheckerFilterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProgressiveLoanModelCheckerFilter obj = new ProgressiveLoanModelCheckerFilter();
        assertNotNull(obj);
    }
}