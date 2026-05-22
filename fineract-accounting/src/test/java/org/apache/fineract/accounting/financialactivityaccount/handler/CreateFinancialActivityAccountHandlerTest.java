package org.apache.fineract.accounting.financialactivityaccount.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateFinancialActivityAccountHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateFinancialActivityAccountHandler obj = new CreateFinancialActivityAccountHandler();
        assertNotNull(obj);
    }
}