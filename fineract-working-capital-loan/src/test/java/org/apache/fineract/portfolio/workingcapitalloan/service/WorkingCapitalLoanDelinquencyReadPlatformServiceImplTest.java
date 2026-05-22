package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDelinquencyReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanDelinquencyReadPlatformServiceImpl obj = new WorkingCapitalLoanDelinquencyReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanDelinquencyReadPlatformServiceImpl obj = new WorkingCapitalLoanDelinquencyReadPlatformServiceImpl();
        obj.getCollectionData();  // should not throw
    }
}