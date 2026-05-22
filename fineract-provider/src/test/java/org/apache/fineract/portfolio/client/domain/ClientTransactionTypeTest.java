package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientTransactionTypeTest {

    @Test
    @DisplayName("Test ClientTransactionType enum values")
    void testValues() throws Exception {
        ClientTransactionType[] vals = ClientTransactionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ClientTransactionType v : vals) {
            assertEquals(v, ClientTransactionType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ClientTransactionType v : ClientTransactionType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ClientTransactionType v : ClientTransactionType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (ClientTransactionType v : ClientTransactionType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (ClientTransactionType v : ClientTransactionType.values()) {
            assertNotNull(v.toString());
        }
    }
}