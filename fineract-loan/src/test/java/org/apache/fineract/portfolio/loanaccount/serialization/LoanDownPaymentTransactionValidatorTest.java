package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDownPaymentTransactionValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanDownPaymentTransactionValidator obj = new LoanDownPaymentTransactionValidator();
        assertNotNull(obj);
    }
}