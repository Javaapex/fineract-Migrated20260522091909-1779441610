package org.apache.fineract.portfolio.account.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransfersApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(AccountTransfersApiConstants.class);
        assertNotNull(AccountTransfersApiConstants.ACCOUNT_TRANSFER_RESOURCE_NAME);
        assertNotNull(AccountTransfersApiConstants.transferDateParamName);
        assertNotNull(AccountTransfersApiConstants.transferAmountParamName);
        assertNotNull(AccountTransfersApiConstants.transferDescriptionParamName);
        assertNotNull(AccountTransfersApiConstants.currencyParamName);
    }
}