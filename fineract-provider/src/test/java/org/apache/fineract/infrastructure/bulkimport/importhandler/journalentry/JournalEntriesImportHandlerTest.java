package org.apache.fineract.infrastructure.bulkimport.importhandler.journalentry;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntriesImportHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JournalEntriesImportHandler obj = new JournalEntriesImportHandler(null);
        assertNotNull(obj);
    }
}