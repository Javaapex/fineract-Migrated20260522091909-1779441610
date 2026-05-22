package org.apache.fineract.portfolio.loanorigination.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanApplicationOriginatorDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanApplicationOriginatorData obj = new LoanApplicationOriginatorData();
        assertNotNull(obj);
    }
}