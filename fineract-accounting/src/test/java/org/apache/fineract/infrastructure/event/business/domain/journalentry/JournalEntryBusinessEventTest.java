package org.apache.fineract.infrastructure.event.business.domain.journalentry;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryBusinessEventTest {

    @Test
    @DisplayName("Test abstract class exists")
    void testClassExists() throws Exception {
        assertNotNull(JournalEntryBusinessEvent.class);
    }
}
