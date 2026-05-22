package org.apache.fineract.portfolio.loanorigination.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorHelperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginatorHelper obj = new LoanOriginatorHelper();
        assertNotNull(obj);
    }
}