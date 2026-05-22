package org.apache.fineract.accounting.journalentry.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReverseJournalEntryCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReverseJournalEntryCommandHandler obj = new ReverseJournalEntryCommandHandler();
        assertNotNull(obj);
    }
}