package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanScheduleValidator obj = new LoanScheduleValidator(null);
        assertNotNull(obj);
    }
}