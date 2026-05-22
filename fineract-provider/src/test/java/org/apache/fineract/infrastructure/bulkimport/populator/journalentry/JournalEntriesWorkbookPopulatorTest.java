package org.apache.fineract.infrastructure.bulkimport.populator.journalentry;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntriesWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JournalEntriesWorkbookPopulator obj = new JournalEntriesWorkbookPopulator(null, null, null);
        assertNotNull(obj);
    }
}