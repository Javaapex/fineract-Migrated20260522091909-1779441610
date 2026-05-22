package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsEventTest {

    @Test
    @DisplayName("Test SavingsEvent enum values")
    void testValues() throws Exception {
        SavingsEvent[] vals = SavingsEvent.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsEvent v : vals) {
            assertEquals(v, SavingsEvent.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (SavingsEvent v : SavingsEvent.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (SavingsEvent v : SavingsEvent.values()) {
            assertNotNull(v.toString());
        }
    }
}