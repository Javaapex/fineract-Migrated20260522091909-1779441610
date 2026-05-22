package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecalculationFrequencyTypeTest {

    @Test
    @DisplayName("Test RecalculationFrequencyType enum values")
    void testValues() throws Exception {
        RecalculationFrequencyType[] vals = RecalculationFrequencyType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (RecalculationFrequencyType v : vals) {
            assertEquals(v, RecalculationFrequencyType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (RecalculationFrequencyType v : RecalculationFrequencyType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (RecalculationFrequencyType v : RecalculationFrequencyType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (RecalculationFrequencyType v : RecalculationFrequencyType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isSameAsRepayment")
    void test_isSameAsRepayment() throws Exception {
        for (RecalculationFrequencyType v : RecalculationFrequencyType.values()) {
            assertNotNull(v.isSameAsRepayment());
        }
    }

    @Test
    @DisplayName("Test isDaily")
    void test_isDaily() throws Exception {
        for (RecalculationFrequencyType v : RecalculationFrequencyType.values()) {
            assertNotNull(v.isDaily());
        }
    }
}