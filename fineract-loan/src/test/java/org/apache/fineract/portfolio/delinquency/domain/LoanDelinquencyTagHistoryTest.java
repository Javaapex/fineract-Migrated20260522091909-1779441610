package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDelinquencyTagHistoryTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanDelinquencyTagHistory obj = new LoanDelinquencyTagHistory(null, null, null, null);
        assertNotNull(obj);
    }
}