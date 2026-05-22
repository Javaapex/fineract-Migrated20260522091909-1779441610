package org.apache.fineract.portfolio.loanorigination.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginatorData obj = new LoanOriginatorData();
        assertNotNull(obj);
    }
}