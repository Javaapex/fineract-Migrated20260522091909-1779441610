package org.apache.fineract.portfolio.delinquency.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDelinquencyActionDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanDelinquencyActionData obj = new LoanDelinquencyActionData(null);
        assertNotNull(obj);
    }
}