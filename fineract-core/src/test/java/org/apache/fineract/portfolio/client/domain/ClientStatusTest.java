package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientStatusTest {

    @Test
    @DisplayName("Test ClientStatus enum values")
    void testValues() throws Exception {
        ClientStatus[] vals = ClientStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ClientStatus v : vals) {
            assertEquals(v, ClientStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (ClientStatus v : ClientStatus.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test fromString")
    void test_fromString() throws Exception {
        for (ClientStatus v : ClientStatus.values()) {
            assertNotNull(v.fromString());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (ClientStatus v : ClientStatus.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ClientStatus v : ClientStatus.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ClientStatus v : ClientStatus.values()) {
            assertNotNull(v.getCode());
        }
    }
}