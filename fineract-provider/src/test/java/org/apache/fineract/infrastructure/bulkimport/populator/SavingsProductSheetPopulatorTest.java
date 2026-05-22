package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsProductSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SavingsProductSheetPopulator.class);
        assertNotNull(SavingsProductSheetPopulator.ID_COL);
        assertNotNull(SavingsProductSheetPopulator.NAME_COL);
        assertNotNull(SavingsProductSheetPopulator.NOMINAL_ANNUAL_INTEREST_RATE_COL);
        assertNotNull(SavingsProductSheetPopulator.INTEREST_COMPOUNDING_PERIOD_COL);
        assertNotNull(SavingsProductSheetPopulator.INTEREST_POSTING_PERIOD_COL);
        assertNotNull(SavingsProductSheetPopulator.INTEREST_CALCULATION_COL);
        assertNotNull(SavingsProductSheetPopulator.INTEREST_CALCULATION_DAYS_IN_YEAR_COL);
        assertNotNull(SavingsProductSheetPopulator.MIN_OPENING_BALANCE_COL);
        assertNotNull(SavingsProductSheetPopulator.LOCKIN_PERIOD_COL);
        assertNotNull(SavingsProductSheetPopulator.LOCKIN_PERIOD_FREQUENCY_COL);
        assertNotNull(SavingsProductSheetPopulator.CURRENCY_COL);
        assertNotNull(SavingsProductSheetPopulator.DECIMAL_PLACES_COL);
        assertNotNull(SavingsProductSheetPopulator.IN_MULTIPLES_OF_COL);
        assertNotNull(SavingsProductSheetPopulator.WITHDRAWAL_FEE_COL);
        assertNotNull(SavingsProductSheetPopulator.ALLOW_OVERDRAFT_COL);
        assertNotNull(SavingsProductSheetPopulator.OVERDRAFT_LIMIT_COL);
    }
}