package org.apache.fineract.accounting.journalentry.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JournalEntryCommandFromApiJsonDeserializer obj = new JournalEntryCommandFromApiJsonDeserializer();
        assertNotNull(obj);
    }
}