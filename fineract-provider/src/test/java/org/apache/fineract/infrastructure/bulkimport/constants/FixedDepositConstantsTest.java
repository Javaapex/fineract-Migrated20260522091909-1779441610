package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(FixedDepositConstants.class);
        assertNotNull(FixedDepositConstants.OFFICE_NAME_COL);
        assertNotNull(FixedDepositConstants.CLIENT_NAME_COL);
        assertNotNull(FixedDepositConstants.PRODUCT_COL);
        assertNotNull(FixedDepositConstants.FIELD_OFFICER_NAME_COL);
        assertNotNull(FixedDepositConstants.SUBMITTED_ON_DATE_COL);
        assertNotNull(FixedDepositConstants.APPROVED_DATE_COL);
        assertNotNull(FixedDepositConstants.ACTIVATION_DATE_COL);
        assertNotNull(FixedDepositConstants.INTEREST_COMPOUNDING_PERIOD_COL);
        assertNotNull(FixedDepositConstants.INTEREST_POSTING_PERIOD_COL);
        assertNotNull(FixedDepositConstants.INTEREST_CALCULATION_COL);
        assertNotNull(FixedDepositConstants.INTEREST_CALCULATION_DAYS_IN_YEAR_COL);
        assertNotNull(FixedDepositConstants.LOCKIN_PERIOD_COL);
        assertNotNull(FixedDepositConstants.LOCKIN_PERIOD_FREQUENCY_COL);
        assertNotNull(FixedDepositConstants.DEPOSIT_AMOUNT_COL);
        assertNotNull(FixedDepositConstants.DEPOSIT_PERIOD_COL);
        assertNotNull(FixedDepositConstants.DEPOSIT_PERIOD_FREQUENCY_COL);
        assertNotNull(FixedDepositConstants.EXTERNAL_ID_COL);
        assertNotNull(FixedDepositConstants.CHARGE_ID_1);
        assertNotNull(FixedDepositConstants.CHARGE_AMOUNT_1);
        assertNotNull(FixedDepositConstants.CHARGE_DUE_DATE_1);
    }
}