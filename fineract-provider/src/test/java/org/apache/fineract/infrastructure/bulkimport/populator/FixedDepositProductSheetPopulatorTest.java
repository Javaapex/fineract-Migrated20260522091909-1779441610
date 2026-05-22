package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositProductSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(FixedDepositProductSheetPopulator.class);
        assertNotNull(FixedDepositProductSheetPopulator.ID_COL);
        assertNotNull(FixedDepositProductSheetPopulator.NAME_COL);
        assertNotNull(FixedDepositProductSheetPopulator.SHORT_NAME_COL);
        assertNotNull(FixedDepositProductSheetPopulator.NOMINAL_ANNUAL_INTEREST_RATE_COL);
        assertNotNull(FixedDepositProductSheetPopulator.INTEREST_COMPOUNDING_PERIOD_COL);
        assertNotNull(FixedDepositProductSheetPopulator.INTEREST_POSTING_PERIOD_COL);
        assertNotNull(FixedDepositProductSheetPopulator.INTEREST_CALCULATION_COL);
        assertNotNull(FixedDepositProductSheetPopulator.INTEREST_CALCULATION_DAYS_IN_YEAR_COL);
        assertNotNull(FixedDepositProductSheetPopulator.LOCKIN_PERIOD_COL);
        assertNotNull(FixedDepositProductSheetPopulator.LOCKIN_PERIOD_FREQUENCY_COL);
        assertNotNull(FixedDepositProductSheetPopulator.CURRENCY_COL);
        assertNotNull(FixedDepositProductSheetPopulator.MIN_DEPOSIT_COL);
        assertNotNull(FixedDepositProductSheetPopulator.MAX_DEPOSIT_COL);
        assertNotNull(FixedDepositProductSheetPopulator.DEPOSIT_COL);
        assertNotNull(FixedDepositProductSheetPopulator.MIN_DEPOSIT_TERM_COL);
        assertNotNull(FixedDepositProductSheetPopulator.MIN_DEPOSIT_TERM_TYPE_COL);
        assertNotNull(FixedDepositProductSheetPopulator.MAX_DEPOSIT_TERM_COL);
        assertNotNull(FixedDepositProductSheetPopulator.MAX_DEPOSIT_TERM_TYPE_COL);
        assertNotNull(FixedDepositProductSheetPopulator.PRECLOSURE_PENAL_APPLICABLE_COL);
        assertNotNull(FixedDepositProductSheetPopulator.PRECLOSURE_PENAL_INTEREST_COL);
    }
}