package org.apache.fineract.portfolio.note.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteTypeTest {

    @Test
    @DisplayName("Test NoteType enum values")
    void testValues() throws Exception {
        NoteType[] vals = NoteType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (NoteType v : vals) {
            assertEquals(v, NoteType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (NoteType v : NoteType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (NoteType v : NoteType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test getApiUrl")
    void test_getApiUrl() throws Exception {
        for (NoteType v : NoteType.values()) {
            assertNotNull(v.getApiUrl());
        }
    }

    @Test
    @DisplayName("Test getDescription")
    void test_getDescription() throws Exception {
        for (NoteType v : NoteType.values()) {
            assertNotNull(v.getDescription());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (NoteType v : NoteType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}