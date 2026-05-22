package org.apache.fineract.accounting.financialactivityaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FinancialActivityData obj = new FinancialActivityData();
        assertNotNull(obj);
    }
}