package org.apache.fineract.portfolio.collectionsheet.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollectionSheetBulkDisbursalCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CollectionSheetBulkDisbursalCommandFromApiJsonDeserializer obj = new CollectionSheetBulkDisbursalCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}