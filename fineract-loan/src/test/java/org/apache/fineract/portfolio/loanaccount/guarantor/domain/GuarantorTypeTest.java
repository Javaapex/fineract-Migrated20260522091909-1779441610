package org.apache.fineract.portfolio.loanaccount.guarantor.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorTypeTest {

    @Test
    @DisplayName("Test GuarantorType enum values")
    void testValues() throws Exception {
        GuarantorType[] vals = GuarantorType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (GuarantorType v : vals) {
            assertEquals(v, GuarantorType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (GuarantorType v : GuarantorType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (GuarantorType v : GuarantorType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (GuarantorType v : GuarantorType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getMinValue")
    void test_getMinValue() throws Exception {
        for (GuarantorType v : GuarantorType.values()) {
            assertNotNull(v.getMinValue());
        }
    }

    @Test
    @DisplayName("Test getMaxValue")
    void test_getMaxValue() throws Exception {
        for (GuarantorType v : GuarantorType.values()) {
            assertNotNull(v.getMaxValue());
        }
    }
}