package org.apache.fineract.portfolio.loanorigination.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorDataValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginatorDataValidator obj = new LoanOriginatorDataValidator();
        assertNotNull(obj);
    }
}