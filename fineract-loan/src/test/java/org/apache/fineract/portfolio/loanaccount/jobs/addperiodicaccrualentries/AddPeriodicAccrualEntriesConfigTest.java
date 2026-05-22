package org.apache.fineract.portfolio.loanaccount.jobs.addperiodicaccrualentries;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddPeriodicAccrualEntriesConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddPeriodicAccrualEntriesConfig obj = new AddPeriodicAccrualEntriesConfig();
        assertNotNull(obj);
    }
}