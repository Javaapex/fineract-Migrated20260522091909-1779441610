package org.apache.fineract.accounting.journalentry.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefineOpeningBalanceCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefineOpeningBalanceCommandHandler obj = new DefineOpeningBalanceCommandHandler();
        assertNotNull(obj);
    }
}