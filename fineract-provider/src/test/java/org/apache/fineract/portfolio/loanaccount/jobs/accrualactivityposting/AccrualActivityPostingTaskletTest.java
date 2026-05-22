package org.apache.fineract.portfolio.loanaccount.jobs.accrualactivityposting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccrualActivityPostingTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccrualActivityPostingTasklet obj = new AccrualActivityPostingTasklet();
        assertNotNull(obj);
    }
}