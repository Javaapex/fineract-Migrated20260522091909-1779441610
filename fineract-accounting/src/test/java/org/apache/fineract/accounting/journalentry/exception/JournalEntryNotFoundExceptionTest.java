package org.apache.fineract.accounting.journalentry.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JournalEntryNotFoundException obj = new JournalEntryNotFoundException(null);
        assertNotNull(obj);
    }
}