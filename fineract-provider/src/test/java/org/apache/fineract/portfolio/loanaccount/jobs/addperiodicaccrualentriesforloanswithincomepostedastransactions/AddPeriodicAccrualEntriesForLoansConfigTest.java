package org.apache.fineract.portfolio.loanaccount.jobs.addperiodicaccrualentriesforloanswithincomepostedastransactions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddPeriodicAccrualEntriesForLoansConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddPeriodicAccrualEntriesForLoansConfig obj = new AddPeriodicAccrualEntriesForLoansConfig();
        assertNotNull(obj);
    }
}