package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SharedAccountsConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SharedAccountsConstants.class);
        assertNotNull(SharedAccountsConstants.CLIENT_NAME_COL);
        assertNotNull(SharedAccountsConstants.PRODUCT_COL);
        assertNotNull(SharedAccountsConstants.SUBMITTED_ON_COL);
        assertNotNull(SharedAccountsConstants.EXTERNAL_ID_COL);
        assertNotNull(SharedAccountsConstants.CURRENCY_COL);
        assertNotNull(SharedAccountsConstants.DECIMAL_PLACES_COL);
        assertNotNull(SharedAccountsConstants.TOTAL_NO_SHARES_COL);
        assertNotNull(SharedAccountsConstants.TODAYS_PRICE_COL);
        assertNotNull(SharedAccountsConstants.CURRENCY_IN_MULTIPLES_COL);
        assertNotNull(SharedAccountsConstants.DEFAULT_SAVINGS_AC_COL);
        assertNotNull(SharedAccountsConstants.MINIMUM_ACTIVE_PERIOD_IN_DAYS_COL);
        assertNotNull(SharedAccountsConstants.LOCK_IN_PERIOD_COL);
        assertNotNull(SharedAccountsConstants.LOCK_IN_PERIOD_FREQUENCY_TYPE);
        assertNotNull(SharedAccountsConstants.APPLICATION_DATE_COL);
        assertNotNull(SharedAccountsConstants.ALLOW_DIVIDEND_CALCULATION_FOR_INACTIVE_CLIENTS_COL);
        assertNotNull(SharedAccountsConstants.CHARGES_NAME_1_COL);
        assertNotNull(SharedAccountsConstants.CHARGES_AMOUNT_1_COL);
        assertNotNull(SharedAccountsConstants.CHARGES_NAME_2_COL);
        assertNotNull(SharedAccountsConstants.CHARGES_AMOUNT_2_COL);
        assertNotNull(SharedAccountsConstants.CHARGES_NAME_3_COL);
    }
}