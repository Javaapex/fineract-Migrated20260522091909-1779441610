package org.apache.fineract.accounting.financialactivityaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FinancialActivityAccountsApiResource obj = new FinancialActivityAccountsApiResource();
        assertNotNull(obj);
    }
}