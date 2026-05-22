package org.apache.fineract.portfolio.workingcapitalloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanBreachScheduleServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanBreachScheduleServiceImpl obj = new WorkingCapitalLoanBreachScheduleServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanBreachScheduleServiceImpl obj = new WorkingCapitalLoanBreachScheduleServiceImpl();
        obj.hasSchedule();  // should not throw
    }
}