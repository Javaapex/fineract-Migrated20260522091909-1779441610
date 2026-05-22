package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LegalFormTest {

    @Test
    @DisplayName("Test LegalForm enum values")
    void testValues() throws Exception {
        LegalForm[] vals = LegalForm.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LegalForm v : vals) {
            assertEquals(v, LegalForm.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LegalForm v : LegalForm.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isPerson")
    void test_isPerson() throws Exception {
        for (LegalForm v : LegalForm.values()) {
            assertNotNull(v.isPerson());
        }
    }

    @Test
    @DisplayName("Test isEntity")
    void test_isEntity() throws Exception {
        for (LegalForm v : LegalForm.values()) {
            assertNotNull(v.isEntity());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (LegalForm v : LegalForm.values()) {
            assertNotNull(v.toString());
        }
    }
}