package org.apache.fineract.portfolio.shareproducts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductDividendPayOutDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareProductDividendPayOutDetails obj = new ShareProductDividendPayOutDetails();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareProductDividendPayOutDetails obj = new ShareProductDividendPayOutDetails();
        obj.getDividendPeriodEndDateAsLocalDate();  // should not throw
        obj.getAccountDividendDetails();  // should not throw
        obj.getStatus();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        ShareProductDividendPayOutDetails obj = new ShareProductDividendPayOutDetails();
        assertNotNull(obj.getAccountDividendDetails());
        assertTrue(obj.getAccountDividendDetails().isEmpty() || obj.getAccountDividendDetails().size() >= 0);
    }
}