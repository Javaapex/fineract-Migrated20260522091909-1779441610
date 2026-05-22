package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyBucketTypeTest {

    @Test
    @DisplayName("Test DelinquencyBucketType enum values")
    void testValues() throws Exception {
        DelinquencyBucketType[] vals = DelinquencyBucketType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DelinquencyBucketType v : vals) {
            assertEquals(v, DelinquencyBucketType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptions")
    void test_toStringEnumOptions() throws Exception {
        for (DelinquencyBucketType v : DelinquencyBucketType.values()) {
            assertNotNull(v.toStringEnumOptions());
        }
    }

    @Test
    @DisplayName("Test toData")
    void test_toData() throws Exception {
        for (DelinquencyBucketType v : DelinquencyBucketType.values()) {
            assertNotNull(v.toData());
        }
    }
}