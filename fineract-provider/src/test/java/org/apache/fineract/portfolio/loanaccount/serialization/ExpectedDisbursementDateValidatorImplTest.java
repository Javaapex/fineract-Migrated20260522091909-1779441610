package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExpectedDisbursementDateValidatorImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExpectedDisbursementDateValidatorImpl obj = new ExpectedDisbursementDateValidatorImpl();
        assertNotNull(obj);
    }
}