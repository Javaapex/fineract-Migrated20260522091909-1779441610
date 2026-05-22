package org.apache.fineract.organisation.teller.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TellerJournalTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TellerJournal obj = new TellerJournal();
        assertNotNull(obj);
    }
}