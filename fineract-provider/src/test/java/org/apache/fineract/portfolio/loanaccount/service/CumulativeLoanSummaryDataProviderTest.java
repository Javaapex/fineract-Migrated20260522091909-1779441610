package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CumulativeLoanSummaryDataProviderTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CumulativeLoanSummaryDataProvider obj = new CumulativeLoanSummaryDataProvider();
        assertNotNull(obj);
    }
}