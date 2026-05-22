package org.apache.fineract.portfolio.loanaccount.jobs.addperiodicaccrualentries;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddPeriodicAccrualEntriesTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddPeriodicAccrualEntriesTasklet obj = new AddPeriodicAccrualEntriesTasklet();
        assertNotNull(obj);
    }
}