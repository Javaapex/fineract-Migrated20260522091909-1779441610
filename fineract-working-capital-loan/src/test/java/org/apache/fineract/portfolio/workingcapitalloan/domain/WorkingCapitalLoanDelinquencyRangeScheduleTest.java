package org.apache.fineract.portfolio.workingcapitalloan.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDelinquencyRangeScheduleTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanDelinquencyRangeSchedule obj = new WorkingCapitalLoanDelinquencyRangeSchedule();
        assertNotNull(obj);
    }
}