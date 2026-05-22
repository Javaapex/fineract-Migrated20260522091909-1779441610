package org.apache.fineract.portfolio.loanproduct.calc.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OverdueBalanceCorrectionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OverdueBalanceCorrection obj = new OverdueBalanceCorrection();
        assertNotNull(obj);
    }
}