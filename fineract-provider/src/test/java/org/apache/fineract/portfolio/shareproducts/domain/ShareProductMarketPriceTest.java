package org.apache.fineract.portfolio.shareproducts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductMarketPriceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareProductMarketPrice obj = new ShareProductMarketPrice();
        assertNotNull(obj);
        obj.setShareProduct(null);
        obj.setStartDate(null);
        assertEquals(null, obj.getStartDate());
        obj.setShareValue(java.math.BigDecimal.ONE);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareProductMarketPrice obj = new ShareProductMarketPrice();
        obj.getPrice();  // should not throw
    }
}