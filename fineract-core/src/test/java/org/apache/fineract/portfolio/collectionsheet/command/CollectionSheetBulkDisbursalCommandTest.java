package org.apache.fineract.portfolio.collectionsheet.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetBulkDisbursalCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollectionSheetBulkDisbursalCommand obj = new CollectionSheetBulkDisbursalCommand(null, null, null);
        assertNotNull(obj);
        obj.getNote();
        obj.getDisburseTransactions();
        obj.getTransactionDate();
    }
}