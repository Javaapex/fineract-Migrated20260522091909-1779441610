package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(JournalEntryConstants.class);
        assertNotNull(JournalEntryConstants.OFFICE_NAME_COL);
        assertNotNull(JournalEntryConstants.TRANSACION_ON_DATE_COL);
        assertNotNull(JournalEntryConstants.CURRENCY_NAME_COL);
        assertNotNull(JournalEntryConstants.PAYMENT_TYPE_ID_COL);
        assertNotNull(JournalEntryConstants.TRANSACTION_ID_COL);
        assertNotNull(JournalEntryConstants.GL_ACCOUNT_ID_CREDIT_COL);
        assertNotNull(JournalEntryConstants.AMOUNT_CREDIT_COL);
        assertNotNull(JournalEntryConstants.GL_ACCOUNT_ID_DEBIT_COL);
        assertNotNull(JournalEntryConstants.AMOUNT_DEBIT_COL);
        assertNotNull(JournalEntryConstants.STATUS_COL);
        assertNotNull(JournalEntryConstants.ACCOUNT_NO_COL);
        assertNotNull(JournalEntryConstants.CHECK_NO_COL);
        assertNotNull(JournalEntryConstants.ROUTING_CODE_COL);
        assertNotNull(JournalEntryConstants.RECEIPT_NO_COL);
        assertNotNull(JournalEntryConstants.BANK_NO_COL);
        assertNotNull(JournalEntryConstants.COMMENTS_COL);
    }
}