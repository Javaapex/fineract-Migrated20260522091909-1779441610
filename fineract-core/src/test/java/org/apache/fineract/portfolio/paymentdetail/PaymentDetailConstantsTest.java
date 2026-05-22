package org.apache.fineract.portfolio.paymentdetail;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentDetailConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(PaymentDetailConstants.class);
        assertNotNull(PaymentDetailConstants.paymentTypeCodeName);
        assertNotNull(PaymentDetailConstants.paymentTypeParamName);
        assertNotNull(PaymentDetailConstants.accountNumberParamName);
        assertNotNull(PaymentDetailConstants.checkNumberParamName);
        assertNotNull(PaymentDetailConstants.routingCodeParamName);
        assertNotNull(PaymentDetailConstants.receiptNumberParamName);
        assertNotNull(PaymentDetailConstants.bankNumberParamName);
        assertNotNull(PaymentDetailConstants.officeOptionsParamName);
    }
}