package org.apache.fineract.infrastructure.bulkimport.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BulkImportEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        BulkImportEvent obj = new BulkImportEvent(null, null, null, "test", null, null, null, null, 1L);
        assertNotNull(obj);
    }
}