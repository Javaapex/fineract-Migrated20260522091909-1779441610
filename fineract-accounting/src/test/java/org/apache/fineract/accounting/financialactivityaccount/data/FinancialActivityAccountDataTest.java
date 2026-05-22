package org.apache.fineract.accounting.financialactivityaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FinancialActivityAccountData obj = new FinancialActivityAccountData();
        assertNotNull(obj);
    }
}