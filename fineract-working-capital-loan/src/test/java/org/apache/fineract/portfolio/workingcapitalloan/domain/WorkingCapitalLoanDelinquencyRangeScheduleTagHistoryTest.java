package org.apache.fineract.portfolio.workingcapitalloan.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDelinquencyRangeScheduleTagHistoryTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        WorkingCapitalLoanDelinquencyRangeScheduleTagHistory obj = new WorkingCapitalLoanDelinquencyRangeScheduleTagHistory(null, null, null, null, null, java.math.BigDecimal.ONE);
        assertNotNull(obj);
    }
}