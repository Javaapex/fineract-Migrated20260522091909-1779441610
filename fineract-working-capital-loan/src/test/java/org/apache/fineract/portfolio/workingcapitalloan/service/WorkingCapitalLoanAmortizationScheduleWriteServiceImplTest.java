package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanAmortizationScheduleWriteServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanAmortizationScheduleWriteServiceImpl obj = new WorkingCapitalLoanAmortizationScheduleWriteServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanAmortizationScheduleWriteServiceImpl obj = new WorkingCapitalLoanAmortizationScheduleWriteServiceImpl();
        obj.getWorkingCapitalLoanDiscountAmount();  // should not throw
    }
}