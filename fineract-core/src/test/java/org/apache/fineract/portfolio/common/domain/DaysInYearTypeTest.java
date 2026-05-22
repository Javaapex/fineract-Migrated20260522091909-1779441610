package org.apache.fineract.portfolio.common.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DaysInYearTypeTest {

    @Test
    @DisplayName("Test DaysInYearType enum values")
    void testValues() throws Exception {
        DaysInYearType[] vals = DaysInYearType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DaysInYearType v : vals) {
            assertEquals(v, DaysInYearType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (DaysInYearType v : DaysInYearType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (DaysInYearType v : DaysInYearType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (DaysInYearType v : DaysInYearType.values()) {
            assertNotNull(v.integerValues());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (DaysInYearType v : DaysInYearType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isActual")
    void test_isActual() throws Exception {
        for (DaysInYearType v : DaysInYearType.values()) {
            assertNotNull(v.isActual());
        }
    }
}