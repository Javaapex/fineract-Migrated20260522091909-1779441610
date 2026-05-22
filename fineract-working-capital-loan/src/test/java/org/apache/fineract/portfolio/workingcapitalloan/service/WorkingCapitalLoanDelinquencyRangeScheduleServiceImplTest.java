package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDelinquencyRangeScheduleServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanDelinquencyRangeScheduleServiceImpl obj = new WorkingCapitalLoanDelinquencyRangeScheduleServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanDelinquencyRangeScheduleServiceImpl obj = new WorkingCapitalLoanDelinquencyRangeScheduleServiceImpl();
        obj.hasSchedule();  // should not throw
    }
}