package org.apache.fineract.infrastructure.bulkimport.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlobalEntityTypeTest {

    @Test
    @DisplayName("Test GlobalEntityType enum values")
    void testValues() throws Exception {
        GlobalEntityType[] vals = GlobalEntityType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (GlobalEntityType v : vals) {
            assertEquals(v, GlobalEntityType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (GlobalEntityType v : GlobalEntityType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test fromCode")
    void test_fromCode() throws Exception {
        for (GlobalEntityType v : GlobalEntityType.values()) {
            assertNotNull(v.fromCode());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (GlobalEntityType v : GlobalEntityType.values()) {
            assertNotNull(v.toString());
        }
    }
}