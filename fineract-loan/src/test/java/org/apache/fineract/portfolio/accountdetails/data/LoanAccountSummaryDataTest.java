package org.apache.fineract.portfolio.accountdetails.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountSummaryDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanAccountSummaryData obj = new LoanAccountSummaryData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}