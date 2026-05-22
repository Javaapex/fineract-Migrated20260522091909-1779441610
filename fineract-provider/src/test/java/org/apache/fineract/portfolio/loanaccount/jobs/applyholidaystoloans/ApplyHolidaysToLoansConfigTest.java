package org.apache.fineract.portfolio.loanaccount.jobs.applyholidaystoloans;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApplyHolidaysToLoansConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ApplyHolidaysToLoansConfig obj = new ApplyHolidaysToLoansConfig();
        assertNotNull(obj);
    }
}