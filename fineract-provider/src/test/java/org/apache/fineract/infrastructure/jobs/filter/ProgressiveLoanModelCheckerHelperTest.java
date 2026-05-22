package org.apache.fineract.infrastructure.jobs.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressiveLoanModelCheckerHelperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProgressiveLoanModelCheckerHelper obj = new ProgressiveLoanModelCheckerHelper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProgressiveLoanModelCheckerHelper obj = new ProgressiveLoanModelCheckerHelper();
        obj.isBypassUser();  // should not throw
        obj.isLoanBehind();  // should not throw
    }
}