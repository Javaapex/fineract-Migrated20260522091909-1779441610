package org.apache.fineract.accounting.journalentry.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateRunningBalanceCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateRunningBalanceCommandHandler obj = new UpdateRunningBalanceCommandHandler();
        assertNotNull(obj);
    }
}