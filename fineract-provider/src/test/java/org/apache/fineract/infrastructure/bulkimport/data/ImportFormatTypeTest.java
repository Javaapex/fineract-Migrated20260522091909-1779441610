package org.apache.fineract.infrastructure.bulkimport.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ImportFormatTypeTest {

    @Test
    @DisplayName("Test ImportFormatType enum values")
    void testValues() throws Exception {
        ImportFormatType[] vals = ImportFormatType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ImportFormatType v : vals) {
            assertEquals(v, ImportFormatType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getFormat")
    void test_getFormat() throws Exception {
        for (ImportFormatType v : ImportFormatType.values()) {
            assertNotNull(v.getFormat());
        }
    }

    @Test
    @DisplayName("Test of")
    void test_of() throws Exception {
        for (ImportFormatType v : ImportFormatType.values()) {
            assertNotNull(v.of());
        }
    }
}