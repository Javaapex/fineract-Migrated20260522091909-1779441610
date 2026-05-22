package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanForeclosureValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanForeclosureValidator obj = new LoanForeclosureValidator();
        assertNotNull(obj);
    }
}