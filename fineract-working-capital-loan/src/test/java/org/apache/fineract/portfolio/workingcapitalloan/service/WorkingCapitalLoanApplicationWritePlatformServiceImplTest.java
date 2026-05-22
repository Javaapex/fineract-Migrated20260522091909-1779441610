package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanApplicationWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanApplicationWritePlatformServiceImpl obj = new WorkingCapitalLoanApplicationWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}