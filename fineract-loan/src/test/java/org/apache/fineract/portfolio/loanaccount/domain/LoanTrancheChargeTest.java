package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTrancheChargeTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanTrancheCharge obj = new LoanTrancheCharge(null, null);
        assertNotNull(obj);
        obj.getCharge();
    }
}