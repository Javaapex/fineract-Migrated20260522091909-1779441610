package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffAccountSummaryCollectionDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StaffAccountSummaryCollectionData obj = new StaffAccountSummaryCollectionData(null, null);
        assertNotNull(obj);
        obj.getId();
        obj.getDisplayName();
        obj.getLoans();
    }
}