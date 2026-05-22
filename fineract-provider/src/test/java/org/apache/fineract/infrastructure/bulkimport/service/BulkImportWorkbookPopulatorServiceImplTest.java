package org.apache.fineract.infrastructure.bulkimport.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BulkImportWorkbookPopulatorServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        BulkImportWorkbookPopulatorServiceImpl obj = new BulkImportWorkbookPopulatorServiceImpl(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getTemplate();
    }
}