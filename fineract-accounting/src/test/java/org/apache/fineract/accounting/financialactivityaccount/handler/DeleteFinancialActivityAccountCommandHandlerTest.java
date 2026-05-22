package org.apache.fineract.accounting.financialactivityaccount.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteFinancialActivityAccountCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DeleteFinancialActivityAccountCommandHandler obj = new DeleteFinancialActivityAccountCommandHandler();
        assertNotNull(obj);
    }
}