package org.apache.fineract.portfolio.loanaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanScheduleApiResource obj = new LoanScheduleApiResource();
        assertNotNull(obj);
    }
}