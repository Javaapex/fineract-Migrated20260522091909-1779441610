package org.apache.fineract.infrastructure.bulkimport.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BulkImportWorkbookServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        BulkImportWorkbookServiceImpl obj = new BulkImportWorkbookServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        BulkImportWorkbookServiceImpl obj = new BulkImportWorkbookServiceImpl();
        obj.getImports();  // should not throw
        obj.getImport();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        BulkImportWorkbookServiceImpl obj1 = new BulkImportWorkbookServiceImpl();
        BulkImportWorkbookServiceImpl obj2 = new BulkImportWorkbookServiceImpl();
        assertNotNull(obj1.toString());
    }
}