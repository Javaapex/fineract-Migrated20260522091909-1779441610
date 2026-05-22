package org.apache.fineract.portfolio.shareaccounts.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountDividendDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountDividendData obj = new ShareAccountDividendData(null, null, null);
        assertNotNull(obj);
    }
}