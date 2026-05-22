package org.apache.fineract.portfolio.common.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DayOfWeekTypeTest {

    @Test
    @DisplayName("Test DayOfWeekType enum values")
    void testValues() throws Exception {
        DayOfWeekType[] vals = DayOfWeekType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DayOfWeekType v : vals) {
            assertEquals(v, DayOfWeekType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (DayOfWeekType v : DayOfWeekType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (DayOfWeekType v : DayOfWeekType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (DayOfWeekType v : DayOfWeekType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}