package org.apache.fineract.portfolio.delinquency.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDelinquencyTagHistoryDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanDelinquencyTagHistoryData obj = new LoanDelinquencyTagHistoryData();
        assertNotNull(obj);
    }
}