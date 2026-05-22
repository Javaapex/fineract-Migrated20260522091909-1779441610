package org.apache.fineract.portfolio.accountdetails.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountSummaryCollectionDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountSummaryCollectionData obj = new AccountSummaryCollectionData(null, null, null, null, null, null);
        assertNotNull(obj);
    }
}