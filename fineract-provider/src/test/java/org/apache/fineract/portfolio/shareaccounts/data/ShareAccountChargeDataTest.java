package org.apache.fineract.portfolio.shareaccounts.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountChargeDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountChargeData obj = new ShareAccountChargeData(1L, java.math.BigDecimal.ONE);
        assertNotNull(obj);
    }
}