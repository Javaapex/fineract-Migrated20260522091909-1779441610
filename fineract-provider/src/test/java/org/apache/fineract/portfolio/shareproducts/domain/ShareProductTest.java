package org.apache.fineract.portfolio.shareproducts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareProduct obj = new ShareProduct();
        assertNotNull(obj);
        obj.setProductName("test");
        assertEquals("test", obj.getProductName());
        obj.setShortName("test");
        assertEquals("test", obj.getShortName());
        obj.setDescription("test");
        obj.setExternalId("test");
        obj.setTotalShares(1L);
        assertEquals(1L, obj.getTotalShares());
        obj.setTotalIssuedShares("test");
        obj.setMonetaryCurrency("test");
        obj.setUnitPrice(java.math.BigDecimal.ONE);
        assertEquals(java.math.BigDecimal.ONE, obj.getUnitPrice());
        obj.setMinimumShares(1L);
        obj.setNominalShares(1L);
        obj.setMaximumShares(1L);
        obj.setMarketPrice("test");
        obj.setCharges(new java.util.HashSet<>());
        obj.setAllowDividendCalculationForInactiveClients(true);
        obj.setLockinPeriod(1);
        obj.setLockPeriodFrequencyType("test");
        obj.setminimumActivePeriod(1);
        obj.setminimumActivePeriodFrequencyType("test");
        obj.setshareCapitalValue("test");
        obj.setAccountingRule(1);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareProduct obj = new ShareProduct();
        obj.getCurrency();  // should not throw
        obj.getSharesIssued();  // should not throw
        obj.getAccountingType();  // should not throw
        obj.isSharesAllowed();  // should not throw
        obj.getSubscribedShares();  // should not throw
        obj.getMinimumClientShares();  // should not throw
        obj.getMaximumClientShares();  // should not throw
        obj.getDefaultClientShares();  // should not throw
    }
}