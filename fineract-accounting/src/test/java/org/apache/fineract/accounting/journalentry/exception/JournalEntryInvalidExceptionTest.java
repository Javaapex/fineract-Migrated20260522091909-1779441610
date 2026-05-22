package org.apache.fineract.accounting.journalentry.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryInvalidExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JournalEntryInvalidException obj = new JournalEntryInvalidException(null, null, null, null);
        assertNotNull(obj);
    }
}