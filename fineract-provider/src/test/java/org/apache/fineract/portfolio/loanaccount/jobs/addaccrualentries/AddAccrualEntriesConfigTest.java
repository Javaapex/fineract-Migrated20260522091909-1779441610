package org.apache.fineract.portfolio.loanaccount.jobs.addaccrualentries;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddAccrualEntriesConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddAccrualEntriesConfig obj = new AddAccrualEntriesConfig();
        assertNotNull(obj);
    }
}