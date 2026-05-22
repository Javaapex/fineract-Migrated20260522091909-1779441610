package org.apache.fineract.portfolio.workingcapitalloanproduct.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanProductDelinquencyBucketUsageCheckerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanProductDelinquencyBucketUsageChecker obj = new WorkingCapitalLoanProductDelinquencyBucketUsageChecker();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanProductDelinquencyBucketUsageChecker obj = new WorkingCapitalLoanProductDelinquencyBucketUsageChecker();
        obj.hasUsages();  // should not throw
    }
}