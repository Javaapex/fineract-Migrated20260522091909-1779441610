package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SavingsConstants.class);
        assertNotNull(SavingsConstants.OFFICE_NAME_COL);
        assertNotNull(SavingsConstants.SAVINGS_TYPE_COL);
        assertNotNull(SavingsConstants.CLIENT_NAME_COL);
        assertNotNull(SavingsConstants.PRODUCT_COL);
        assertNotNull(SavingsConstants.FIELD_OFFICER_NAME_COL);
        assertNotNull(SavingsConstants.SUBMITTED_ON_DATE_COL);
        assertNotNull(SavingsConstants.APPROVED_DATE_COL);
        assertNotNull(SavingsConstants.ACTIVATION_DATE_COL);
        assertNotNull(SavingsConstants.CURRENCY_COL);
        assertNotNull(SavingsConstants.DECIMAL_PLACES_COL);
        assertNotNull(SavingsConstants.IN_MULTIPLES_OF_COL);
        assertNotNull(SavingsConstants.NOMINAL_ANNUAL_INTEREST_RATE_COL);
        assertNotNull(SavingsConstants.INTEREST_COMPOUNDING_PERIOD_COL);
        assertNotNull(SavingsConstants.INTEREST_POSTING_PERIOD_COL);
        assertNotNull(SavingsConstants.INTEREST_CALCULATION_COL);
        assertNotNull(SavingsConstants.INTEREST_CALCULATION_DAYS_IN_YEAR_COL);
        assertNotNull(SavingsConstants.MIN_OPENING_BALANCE_COL);
        assertNotNull(SavingsConstants.LOCKIN_PERIOD_COL);
        assertNotNull(SavingsConstants.LOCKIN_PERIOD_FREQUENCY_COL);
        assertNotNull(SavingsConstants.APPLY_WITHDRAWAL_FEE_FOR_TRANSFERS);
    }
}