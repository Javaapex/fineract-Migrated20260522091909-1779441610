package org.apache.fineract.portfolio.workingcapitalloan.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDelinquencyRangeScheduleDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanDelinquencyRangeScheduleData obj = new WorkingCapitalLoanDelinquencyRangeScheduleData();
        assertNotNull(obj);
    }
}