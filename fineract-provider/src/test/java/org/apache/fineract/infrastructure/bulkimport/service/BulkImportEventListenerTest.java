package org.apache.fineract.infrastructure.bulkimport.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BulkImportEventListenerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BulkImportEventListener obj = new BulkImportEventListener();
        assertNotNull(obj);
    }
}