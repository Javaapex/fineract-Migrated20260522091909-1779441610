package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositProductSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(RecurringDepositProductSheetPopulator.class);
        assertNotNull(RecurringDepositProductSheetPopulator.ID_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.NAME_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.SHORT_NAME_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.NOMINAL_ANNUAL_INTEREST_RATE_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.INTEREST_COMPOUNDING_PERIOD_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.INTEREST_POSTING_PERIOD_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.INTEREST_CALCULATION_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.INTEREST_CALCULATION_DAYS_IN_YEAR_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.LOCKIN_PERIOD_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.LOCKIN_PERIOD_FREQUENCY_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.CURRENCY_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.MIN_DEPOSIT_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.MAX_DEPOSIT_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.DEPOSIT_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.MIN_DEPOSIT_TERM_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.MIN_DEPOSIT_TERM_TYPE_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.MAX_DEPOSIT_TERM_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.MAX_DEPOSIT_TERM_TYPE_COL);
        assertNotNull(RecurringDepositProductSheetPopulator.PRECLOSURE_PENAL_APPLICABLE_COL);
    }
}