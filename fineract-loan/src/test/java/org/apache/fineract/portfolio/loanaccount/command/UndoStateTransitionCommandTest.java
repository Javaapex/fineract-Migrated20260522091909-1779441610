package org.apache.fineract.portfolio.loanaccount.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UndoStateTransitionCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UndoStateTransitionCommand obj = new UndoStateTransitionCommand(null, null);
        assertNotNull(obj);
        obj.getLoanId();
        obj.getNote();
    }
}