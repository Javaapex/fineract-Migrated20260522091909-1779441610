package org.apache.fineract.portfolio.loanaccount.loanschedule.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleAssemblerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanScheduleAssembler obj = new LoanScheduleAssembler();
        assertNotNull(obj);
    }
}