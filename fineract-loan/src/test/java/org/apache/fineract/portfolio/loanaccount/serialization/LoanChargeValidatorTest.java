package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanChargeValidator obj = new LoanChargeValidator();
        assertNotNull(obj);
    }
}