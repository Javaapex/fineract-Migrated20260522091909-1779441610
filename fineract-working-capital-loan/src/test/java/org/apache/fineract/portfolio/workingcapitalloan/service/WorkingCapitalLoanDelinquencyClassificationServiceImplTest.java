package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDelinquencyClassificationServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanDelinquencyClassificationServiceImpl obj = new WorkingCapitalLoanDelinquencyClassificationServiceImpl();
        assertNotNull(obj);
    }
}