package org.apache.fineract.accounting.journalentry.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryRuntimeExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JournalEntryRuntimeException obj = new JournalEntryRuntimeException("test", "test");
        assertNotNull(obj);
    }
}