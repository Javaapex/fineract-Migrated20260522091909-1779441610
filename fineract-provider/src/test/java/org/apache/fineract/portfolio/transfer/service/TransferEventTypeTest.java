package org.apache.fineract.portfolio.transfer.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransferEventTypeTest {

    @Test
    @DisplayName("Test TransferEventType enum values")
    void testValues() throws Exception {
        TransferEventType[] vals = TransferEventType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (TransferEventType v : vals) {
            assertEquals(v, TransferEventType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (TransferEventType v : TransferEventType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (TransferEventType v : TransferEventType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isAcceptance")
    void test_isAcceptance() throws Exception {
        for (TransferEventType v : TransferEventType.values()) {
            assertNotNull(v.isAcceptance());
        }
    }
}