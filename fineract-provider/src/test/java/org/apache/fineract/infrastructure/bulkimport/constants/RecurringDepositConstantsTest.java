package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(RecurringDepositConstants.class);
        assertNotNull(RecurringDepositConstants.OFFICE_NAME_COL);
        assertNotNull(RecurringDepositConstants.CLIENT_NAME_COL);
        assertNotNull(RecurringDepositConstants.PRODUCT_COL);
        assertNotNull(RecurringDepositConstants.FIELD_OFFICER_NAME_COL);
        assertNotNull(RecurringDepositConstants.SUBMITTED_ON_DATE_COL);
        assertNotNull(RecurringDepositConstants.APPROVED_DATE_COL);
        assertNotNull(RecurringDepositConstants.ACTIVATION_DATE_COL);
        assertNotNull(RecurringDepositConstants.INTEREST_COMPOUNDING_PERIOD_COL);
        assertNotNull(RecurringDepositConstants.INTEREST_POSTING_PERIOD_COL);
        assertNotNull(RecurringDepositConstants.INTEREST_CALCULATION_COL);
        assertNotNull(RecurringDepositConstants.INTEREST_CALCULATION_DAYS_IN_YEAR_COL);
        assertNotNull(RecurringDepositConstants.LOCKIN_PERIOD_COL);
        assertNotNull(RecurringDepositConstants.LOCKIN_PERIOD_FREQUENCY_COL);
        assertNotNull(RecurringDepositConstants.RECURRING_DEPOSIT_AMOUNT_COL);
        assertNotNull(RecurringDepositConstants.DEPOSIT_PERIOD_COL);
        assertNotNull(RecurringDepositConstants.DEPOSIT_PERIOD_FREQUENCY_COL);
        assertNotNull(RecurringDepositConstants.DEPOSIT_FREQUENCY_COL);
        assertNotNull(RecurringDepositConstants.DEPOSIT_FREQUENCY_TYPE_COL);
        assertNotNull(RecurringDepositConstants.DEPOSIT_START_DATE_COL);
        assertNotNull(RecurringDepositConstants.IS_MANDATORY_DEPOSIT_COL);
    }
}