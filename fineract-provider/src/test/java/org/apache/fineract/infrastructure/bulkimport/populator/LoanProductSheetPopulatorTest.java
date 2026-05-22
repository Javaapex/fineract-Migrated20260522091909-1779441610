package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(LoanProductSheetPopulator.class);
        assertNotNull(LoanProductSheetPopulator.ID_COL);
        assertNotNull(LoanProductSheetPopulator.NAME_COL);
        assertNotNull(LoanProductSheetPopulator.FUND_NAME_COL);
        assertNotNull(LoanProductSheetPopulator.PRINCIPAL_COL);
        assertNotNull(LoanProductSheetPopulator.MIN_PRINCIPAL_COL);
        assertNotNull(LoanProductSheetPopulator.MAX_PRINCIPAL_COL);
        assertNotNull(LoanProductSheetPopulator.NO_OF_REPAYMENTS_COL);
        assertNotNull(LoanProductSheetPopulator.MIN_REPAYMENTS_COL);
        assertNotNull(LoanProductSheetPopulator.MAX_REPAYMENTS_COL);
        assertNotNull(LoanProductSheetPopulator.REPAYMENT_EVERY_COL);
        assertNotNull(LoanProductSheetPopulator.REPAYMENT_FREQUENCY_COL);
        assertNotNull(LoanProductSheetPopulator.INTEREST_RATE_COL);
        assertNotNull(LoanProductSheetPopulator.MIN_INTEREST_RATE_COL);
        assertNotNull(LoanProductSheetPopulator.MAX_INTEREST_RATE_COL);
        assertNotNull(LoanProductSheetPopulator.INTEREST_RATE_FREQUENCY_COL);
        assertNotNull(LoanProductSheetPopulator.AMORTIZATION_TYPE_COL);
        assertNotNull(LoanProductSheetPopulator.INTEREST_TYPE_COL);
        assertNotNull(LoanProductSheetPopulator.INTEREST_CALCULATION_PERIOD_TYPE_COL);
        assertNotNull(LoanProductSheetPopulator.IN_ARREARS_TOLERANCE_COL);
    }
}