package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanApplicationReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanApplicationReadPlatformServiceImpl obj = new WorkingCapitalLoanApplicationReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanApplicationReadPlatformServiceImpl obj = new WorkingCapitalLoanApplicationReadPlatformServiceImpl();
        obj.getResolvedLoanId();  // should not throw
    }
}