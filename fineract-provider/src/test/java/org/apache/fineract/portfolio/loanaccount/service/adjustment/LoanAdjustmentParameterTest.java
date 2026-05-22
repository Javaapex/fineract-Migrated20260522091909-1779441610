package org.apache.fineract.portfolio.loanaccount.service.adjustment;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAdjustmentParameterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanAdjustmentParameter obj = new LoanAdjustmentParameter();
        assertNotNull(obj);
    }
}