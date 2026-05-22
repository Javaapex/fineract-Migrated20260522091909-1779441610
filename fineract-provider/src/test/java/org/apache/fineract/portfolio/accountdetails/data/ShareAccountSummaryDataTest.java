package org.apache.fineract.portfolio.accountdetails.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountSummaryDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountSummaryData obj = new ShareAccountSummaryData(null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}