package org.apache.fineract.portfolio.loanproduct.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanProductData obj = new LoanProductData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, null, null, null, null, null, null, null, true, 1, java.math.BigDecimal.ONE, null, null, null, null, null, null, null, null, null, null, null, null, true, null, null, null, true, 1, null, true, 1, "test", java.math.BigDecimal.ONE, java.math.BigDecimal.ONE, java.math.BigDecimal.ONE, java.math.BigDecimal.ONE, true, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.hasAccountingEnabled();
        obj.hashCode();
        obj.isInterestRecalculationEnabled();
        obj.isIsInterestRecalculationEnabled();
        obj.isCompoundingToBePostedAsTransaction();
        obj.isIsLinkedToFloatingInterestRates();
        obj.isLinkedToFloatingInterestRates();
        obj.isFloatingInterestRateCalculationAllowed();
        obj.isIsFloatingInterestRateCalculationAllowed();
        obj.isIsEqualAmortization();
    }
}