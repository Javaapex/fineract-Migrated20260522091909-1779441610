package org.apache.fineract.accounting.journalentry.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JournalEntryCommand obj = new JournalEntryCommand();
        assertNotNull(obj);
    }
}