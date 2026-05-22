package org.apache.fineract.portfolio.loanaccount.jobs.applyholidaystoloans;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApplyHolidaysToLoansTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ApplyHolidaysToLoansTasklet obj = new ApplyHolidaysToLoansTasklet();
        assertNotNull(obj);
    }
}