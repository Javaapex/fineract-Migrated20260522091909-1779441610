package org.apache.fineract.accounting.financialactivityaccount.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FinancialActivityAccRequest obj = new FinancialActivityAccRequest();
        assertNotNull(obj);
    }
}