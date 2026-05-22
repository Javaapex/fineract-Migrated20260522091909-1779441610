package org.apache.fineract.accounting.journalentry.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransactionDetailDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TransactionDetailData obj = new TransactionDetailData(null, null, null);
        assertNotNull(obj);
    }
}