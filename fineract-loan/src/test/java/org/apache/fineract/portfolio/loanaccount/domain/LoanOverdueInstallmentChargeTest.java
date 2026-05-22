package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOverdueInstallmentChargeTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOverdueInstallmentCharge obj = new LoanOverdueInstallmentCharge();
        assertNotNull(obj);
    }
}