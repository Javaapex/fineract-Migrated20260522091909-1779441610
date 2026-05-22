package org.apache.fineract.accounting.journalentry.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SharesTransactionDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SharesTransactionDTO obj = new SharesTransactionDTO();
        assertNotNull(obj);
    }
}