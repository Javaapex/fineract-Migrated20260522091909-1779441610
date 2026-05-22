package org.apache.fineract.organisation.teller.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TellerStatusTest {

    @Test
    @DisplayName("Test TellerStatus enum values")
    void testValues() throws Exception {
        TellerStatus[] vals = TellerStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (TellerStatus v : vals) {
            assertEquals(v, TellerStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (TellerStatus v : TellerStatus.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (TellerStatus v : TellerStatus.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test isPending")
    void test_isPending() throws Exception {
        for (TellerStatus v : TellerStatus.values()) {
            assertNotNull(v.isPending());
        }
    }

    @Test
    @DisplayName("Test isActive")
    void test_isActive() throws Exception {
        for (TellerStatus v : TellerStatus.values()) {
            assertNotNull(v.isActive());
        }
    }

    @Test
    @DisplayName("Test isClosed")
    void test_isClosed() throws Exception {
        for (TellerStatus v : TellerStatus.values()) {
            assertNotNull(v.isClosed());
        }
    }
}