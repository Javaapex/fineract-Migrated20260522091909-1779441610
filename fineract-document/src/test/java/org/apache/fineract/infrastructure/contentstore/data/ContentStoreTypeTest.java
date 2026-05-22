package org.apache.fineract.infrastructure.contentstore.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ContentStoreTypeTest {

    @Test
    @DisplayName("Test ContentStoreType enum values")
    void testValues() throws Exception {
        ContentStoreType[] vals = ContentStoreType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ContentStoreType v : vals) {
            assertEquals(v, ContentStoreType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ContentStoreType v : ContentStoreType.values()) {
            assertNotNull(v.getValue());
        }
    }
}