package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanSchedulePeriodDataWrapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanSchedulePeriodDataWrapper obj = new LoanSchedulePeriodDataWrapper();
        assertNotNull(obj);
    }
}