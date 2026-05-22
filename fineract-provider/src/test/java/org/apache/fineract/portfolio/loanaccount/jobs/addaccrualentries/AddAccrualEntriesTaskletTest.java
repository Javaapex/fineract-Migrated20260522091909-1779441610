package org.apache.fineract.portfolio.loanaccount.jobs.addaccrualentries;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddAccrualEntriesTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddAccrualEntriesTasklet obj = new AddAccrualEntriesTasklet();
        assertNotNull(obj);
    }
}