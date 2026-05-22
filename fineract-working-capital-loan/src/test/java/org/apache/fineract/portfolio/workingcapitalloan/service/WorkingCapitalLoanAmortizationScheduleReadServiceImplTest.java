package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanAmortizationScheduleReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanAmortizationScheduleReadServiceImpl obj = new WorkingCapitalLoanAmortizationScheduleReadServiceImpl();
        assertNotNull(obj);
    }
}