package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientIdentifierStatusTest {

    @Test
    @DisplayName("Test ClientIdentifierStatus enum values")
    void testValues() throws Exception {
        ClientIdentifierStatus[] vals = ClientIdentifierStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ClientIdentifierStatus v : vals) {
            assertEquals(v, ClientIdentifierStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (ClientIdentifierStatus v : ClientIdentifierStatus.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isInactive")
    void test_isInactive() throws Exception {
        for (ClientIdentifierStatus v : ClientIdentifierStatus.values()) {
            assertNotNull(v.isInactive());
        }
    }

    @Test
    @DisplayName("Test isActive")
    void test_isActive() throws Exception {
        for (ClientIdentifierStatus v : ClientIdentifierStatus.values()) {
            assertNotNull(v.isActive());
        }
    }
}