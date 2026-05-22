package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransactionConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(TransactionConstants.class);
        assertNotNull(TransactionConstants.OFFICE_NAME_COL);
        assertNotNull(TransactionConstants.CLIENT_NAME_COL);
        assertNotNull(TransactionConstants.SAVINGS_ACCOUNT_NO_COL);
        assertNotNull(TransactionConstants.PRODUCT_COL);
        assertNotNull(TransactionConstants.OPENING_BALANCE_COL);
        assertNotNull(TransactionConstants.TRANSACTION_TYPE_COL);
        assertNotNull(TransactionConstants.AMOUNT_COL);
        assertNotNull(TransactionConstants.TRANSACTION_DATE_COL);
        assertNotNull(TransactionConstants.PAYMENT_TYPE_COL);
        assertNotNull(TransactionConstants.ACCOUNT_NO_COL);
        assertNotNull(TransactionConstants.CHECK_NO_COL);
        assertNotNull(TransactionConstants.ROUTING_CODE_COL);
        assertNotNull(TransactionConstants.RECEIPT_NO_COL);
        assertNotNull(TransactionConstants.BANK_NO_COL);
        assertNotNull(TransactionConstants.NOTE_COL);
        assertNotNull(TransactionConstants.STATUS_COL);
        assertNotNull(TransactionConstants.LOOKUP_CLIENT_NAME_COL);
        assertNotNull(TransactionConstants.LOOKUP_ACCOUNT_NO_COL);
        assertNotNull(TransactionConstants.LOOKUP_PRODUCT_COL);
        assertNotNull(TransactionConstants.LOOKUP_OPENING_BALANCE_COL);
    }
}