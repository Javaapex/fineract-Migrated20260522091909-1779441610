package org.apache.fineract.portfolio.account.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PortfolioAccountDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PortfolioAccountData obj = new PortfolioAccountData(null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getCurrencyCodeFromCurrency();
    }
}