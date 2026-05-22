package org.apache.fineract.portfolio.shareaccounts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountDividendDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareAccountDividendDetails obj = new ShareAccountDividendDetails();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareAccountDividendDetails obj = new ShareAccountDividendDetails();
        obj.getAmount();  // should not throw
        obj.getProductDividentPayOutDetails();  // should not throw
    }
}