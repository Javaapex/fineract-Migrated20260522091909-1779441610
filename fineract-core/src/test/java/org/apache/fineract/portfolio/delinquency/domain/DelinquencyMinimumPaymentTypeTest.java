package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyMinimumPaymentTypeTest {

    @Test
    @DisplayName("Test DelinquencyMinimumPaymentType enum values")
    void testValues() throws Exception {
        DelinquencyMinimumPaymentType[] vals = DelinquencyMinimumPaymentType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DelinquencyMinimumPaymentType v : vals) {
            assertEquals(v, DelinquencyMinimumPaymentType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptions")
    void test_toStringEnumOptions() throws Exception {
        for (DelinquencyMinimumPaymentType v : DelinquencyMinimumPaymentType.values()) {
            assertNotNull(v.toStringEnumOptions());
        }
    }

    @Test
    @DisplayName("Test toData")
    void test_toData() throws Exception {
        for (DelinquencyMinimumPaymentType v : DelinquencyMinimumPaymentType.values()) {
            assertNotNull(v.toData());
        }
    }
}