package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositsApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(DepositsApiConstants.class);
        assertNotNull(DepositsApiConstants.FIXED_DEPOSIT_PRODUCT_RESOURCE_NAME);
        assertNotNull(DepositsApiConstants.RECURRING_DEPOSIT_PRODUCT_RESOURCE_NAME);
        assertNotNull(DepositsApiConstants.FIXED_DEPOSIT_ACCOUNT_RESOURCE_NAME);
        assertNotNull(DepositsApiConstants.RECURRING_DEPOSIT_ACCOUNT_RESOURCE_NAME);
        assertNotNull(DepositsApiConstants.SAVINGS_ACCOUNT_RESOURCE_NAME);
        assertNotNull(DepositsApiConstants.SAVINGS_ACCOUNT_TRANSACTION_RESOURCE_NAME);
        assertNotNull(DepositsApiConstants.SAVINGS_ACCOUNT_CHARGE_RESOURCE_NAME);
        assertNotNull(DepositsApiConstants.summitalAction);
        assertNotNull(DepositsApiConstants.approvalAction);
        assertNotNull(DepositsApiConstants.undoApprovalAction);
        assertNotNull(DepositsApiConstants.rejectAction);
        assertNotNull(DepositsApiConstants.withdrawnByApplicantAction);
        assertNotNull(DepositsApiConstants.activateAction);
        assertNotNull(DepositsApiConstants.modifyApplicationAction);
        assertNotNull(DepositsApiConstants.deleteApplicationAction);
        assertNotNull(DepositsApiConstants.undoTransactionAction);
        assertNotNull(DepositsApiConstants.applyAnnualFeeTransactionAction);
        assertNotNull(DepositsApiConstants.adjustTransactionAction);
        assertNotNull(DepositsApiConstants.closeAction);
        assertNotNull(DepositsApiConstants.preMatureCloseAction);
    }
}