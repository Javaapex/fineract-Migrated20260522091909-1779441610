package org.apache.fineract.portfolio.collectionsheet.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetBulkRepaymentCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollectionSheetBulkRepaymentCommandFromApiJsonDeserializer obj = new CollectionSheetBulkRepaymentCommandFromApiJsonDeserializer(null, null);
        assertNotNull(obj);
    }
}