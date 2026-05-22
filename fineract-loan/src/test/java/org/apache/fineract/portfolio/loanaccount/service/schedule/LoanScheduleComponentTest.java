package org.apache.fineract.portfolio.loanaccount.service.schedule;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleComponentTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanScheduleComponent obj = new LoanScheduleComponent();
        assertNotNull(obj);
    }
}