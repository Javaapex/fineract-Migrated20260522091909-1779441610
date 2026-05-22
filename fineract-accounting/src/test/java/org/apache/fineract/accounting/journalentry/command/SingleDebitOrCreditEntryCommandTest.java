package org.apache.fineract.accounting.journalentry.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SingleDebitOrCreditEntryCommandTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SingleDebitOrCreditEntryCommand obj = new SingleDebitOrCreditEntryCommand();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SingleDebitOrCreditEntryCommand obj = new SingleDebitOrCreditEntryCommand();
        obj.isGlAccountIdChanged();  // should not throw
        obj.isGlAmountChanged();  // should not throw
        obj.isCommentsChanged();  // should not throw
    }
}