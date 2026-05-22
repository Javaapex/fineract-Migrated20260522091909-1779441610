package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDelinquencyActionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanDelinquencyAction obj = new LoanDelinquencyAction(null, null, null, null);
        assertNotNull(obj);
    }
}