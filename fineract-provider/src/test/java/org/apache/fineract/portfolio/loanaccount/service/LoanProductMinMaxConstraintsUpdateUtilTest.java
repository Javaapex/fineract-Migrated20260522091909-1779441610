package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductMinMaxConstraintsUpdateUtilTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductMinMaxConstraintsUpdateUtil obj = new LoanProductMinMaxConstraintsUpdateUtil();
        assertNotNull(obj);
    }
}