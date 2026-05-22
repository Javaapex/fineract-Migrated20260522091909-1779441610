package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SavingsApiConstants.class);
        assertNotNull(SavingsApiConstants.SAVINGS_PRODUCT_RESOURCE_NAME);
        assertNotNull(SavingsApiConstants.SAVINGS_ACCOUNT_RESOURCE_NAME);
        assertNotNull(SavingsApiConstants.SAVINGS_ACCOUNT_TRANSACTION_RESOURCE_NAME);
        assertNotNull(SavingsApiConstants.SAVINGS_ACCOUNT_CHARGE_RESOURCE_NAME);
        assertNotNull(SavingsApiConstants.postInterestValidationOnClosure);
        assertNotNull(SavingsApiConstants.summitalAction);
        assertNotNull(SavingsApiConstants.approvalAction);
        assertNotNull(SavingsApiConstants.undoApprovalAction);
        assertNotNull(SavingsApiConstants.rejectAction);
        assertNotNull(SavingsApiConstants.withdrawnByApplicantAction);
        assertNotNull(SavingsApiConstants.activateAction);
        assertNotNull(SavingsApiConstants.modifyApplicationAction);
        assertNotNull(SavingsApiConstants.deleteApplicationAction);
        assertNotNull(SavingsApiConstants.undoTransactionAction);
        assertNotNull(SavingsApiConstants.applyAnnualFeeTransactionAction);
        assertNotNull(SavingsApiConstants.adjustTransactionAction);
        assertNotNull(SavingsApiConstants.closeAction);
        assertNotNull(SavingsApiConstants.payChargeTransactionAction);
        assertNotNull(SavingsApiConstants.waiveChargeTransactionAction);
        assertNotNull(SavingsApiConstants.updateMaturityDetailsAction);
    }
}