package org.apache.fineract.portfolio.loanaccount.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UndoGLIMLoanApplicationApprovalTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UndoGLIMLoanApplicationApproval obj = new UndoGLIMLoanApplicationApproval();
        assertNotNull(obj);
    }
}