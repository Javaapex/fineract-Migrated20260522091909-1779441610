package org.apache.fineract.portfolio.loanaccount.jobs.addperiodicaccrualentriesforloanswithincomepostedastransactions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddPeriodicAccrualEntriesForLoansTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddPeriodicAccrualEntriesForLoansTasklet obj = new AddPeriodicAccrualEntriesForLoansTasklet();
        assertNotNull(obj);
    }
}