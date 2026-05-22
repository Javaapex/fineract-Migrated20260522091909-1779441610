package org.apache.fineract.portfolio.account.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountTransferDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountTransferDTO obj = new AccountTransferDTO(null, null, null, null, null, null, null, null, null, null, null, null, null, 1, 1, null, null, null, null, null, null, null, true);
        assertNotNull(obj);
        obj.getTransactionDate();
        obj.getTransactionAmount();
        obj.getFromAccountType();
        obj.getToAccountType();
        obj.getFromAccountId();
        obj.getToAccountId();
        obj.getDescription();
        obj.getLocale();
        obj.getFmt();
        obj.getPaymentDetail();
    }
}