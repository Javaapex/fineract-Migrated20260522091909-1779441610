package org.apache.fineract.infrastructure.event.business.domain.journalentry;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanJournalEntryCreatedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanJournalEntryCreatedBusinessEvent obj = new LoanJournalEntryCreatedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
        obj.getAggregateRootId();
    }
}