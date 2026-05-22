package org.apache.fineract.infrastructure.configuration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalConfigurationConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(GlobalConfigurationConstants.class);
        assertNotNull(GlobalConfigurationConstants.MAKER_CHECKER);
        assertNotNull(GlobalConfigurationConstants.AMAZON_S3);
        assertNotNull(GlobalConfigurationConstants.RESCHEDULE_FUTURE_REPAYMENTS);
        assertNotNull(GlobalConfigurationConstants.RESCHEDULE_REPAYMENTS_ON_HOLIDAYS);
        assertNotNull(GlobalConfigurationConstants.ALLOW_TRANSACTIONS_ON_HOLIDAY);
        assertNotNull(GlobalConfigurationConstants.ALLOW_TRANSACTIONS_ON_NON_WORKING_DAY);
        assertNotNull(GlobalConfigurationConstants.CONSTRAINT_APPROACH_FOR_DATATABLES);
        assertNotNull(GlobalConfigurationConstants.PENALTY_WAIT_PERIOD);
        assertNotNull(GlobalConfigurationConstants.FORCE_PASSWORD_RESET_DAYS);
        assertNotNull(GlobalConfigurationConstants.GRACE_ON_PENALTY_POSTING);
        assertNotNull(GlobalConfigurationConstants.SAVINGS_INTEREST_POSTING_CURRENT_PERIOD_END);
        assertNotNull(GlobalConfigurationConstants.FINANCIAL_YEAR_BEGINNING_MONTH);
        assertNotNull(GlobalConfigurationConstants.MIN_CLIENTS_IN_GROUP);
        assertNotNull(GlobalConfigurationConstants.MAX_CLIENTS_IN_GROUP);
        assertNotNull(GlobalConfigurationConstants.MEETINGS_MANDATORY_FOR_JLG_LOANS);
        assertNotNull(GlobalConfigurationConstants.OFFICE_SPECIFIC_PRODUCTS_ENABLED);
        assertNotNull(GlobalConfigurationConstants.RESTRICT_PRODUCTS_TO_USER_OFFICE);
        assertNotNull(GlobalConfigurationConstants.OFFICE_OPENING_BALANCES_CONTRA_ACCOUNT);
        assertNotNull(GlobalConfigurationConstants.ROUNDING_MODE);
        assertNotNull(GlobalConfigurationConstants.BACKDATE_PENALTIES_ENABLED);
    }
}