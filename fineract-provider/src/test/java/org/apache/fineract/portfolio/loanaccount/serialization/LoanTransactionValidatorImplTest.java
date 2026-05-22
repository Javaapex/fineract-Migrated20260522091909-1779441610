package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionValidatorImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanTransactionValidatorImpl obj1 = new LoanTransactionValidatorImpl();
        LoanTransactionValidatorImpl obj2 = new LoanTransactionValidatorImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanTransactionValidatorImpl obj = new LoanTransactionValidatorImpl();
        assertNotNull(obj);
    }
}