package org.apache.fineract.portfolio.collectionsheet.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetBulkRepaymentCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollectionSheetBulkRepaymentCommand obj = new CollectionSheetBulkRepaymentCommand(null, null, null);
        assertNotNull(obj);
        obj.getNote();
        obj.getLoanTransactions();
        obj.getTransactionDate();
    }
}