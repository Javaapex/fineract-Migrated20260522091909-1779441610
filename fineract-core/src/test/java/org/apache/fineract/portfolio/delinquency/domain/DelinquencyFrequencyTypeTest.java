package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyFrequencyTypeTest {

    @Test
    @DisplayName("Test DelinquencyFrequencyType enum values")
    void testValues() throws Exception {
        DelinquencyFrequencyType[] vals = DelinquencyFrequencyType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DelinquencyFrequencyType v : vals) {
            assertEquals(v, DelinquencyFrequencyType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptions")
    void test_toStringEnumOptions() throws Exception {
        for (DelinquencyFrequencyType v : DelinquencyFrequencyType.values()) {
            assertNotNull(v.toStringEnumOptions());
        }
    }

    @Test
    @DisplayName("Test toData")
    void test_toData() throws Exception {
        for (DelinquencyFrequencyType v : DelinquencyFrequencyType.values()) {
            assertNotNull(v.toData());
        }
    }
}