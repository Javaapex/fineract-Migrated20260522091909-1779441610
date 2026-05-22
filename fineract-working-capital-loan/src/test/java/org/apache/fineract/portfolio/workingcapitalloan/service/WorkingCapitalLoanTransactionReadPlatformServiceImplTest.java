package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanTransactionReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanTransactionReadPlatformServiceImpl obj = new WorkingCapitalLoanTransactionReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}