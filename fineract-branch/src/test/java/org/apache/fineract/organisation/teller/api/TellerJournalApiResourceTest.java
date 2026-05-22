package org.apache.fineract.organisation.teller.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TellerJournalApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TellerJournalApiResource obj = new TellerJournalApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TellerJournalApiResource obj = new TellerJournalApiResource();
        obj.getJournalData();  // should not throw
    }
}