package org.apache.fineract.organisation.holiday.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayStatusTypeTest {

    @Test
    @DisplayName("Test HolidayStatusType enum values")
    void testValues() throws Exception {
        HolidayStatusType[] vals = HolidayStatusType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (HolidayStatusType v : vals) {
            assertEquals(v, HolidayStatusType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (HolidayStatusType v : HolidayStatusType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (HolidayStatusType v : HolidayStatusType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (HolidayStatusType v : HolidayStatusType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isPendingActivation")
    void test_isPendingActivation() throws Exception {
        for (HolidayStatusType v : HolidayStatusType.values()) {
            assertNotNull(v.isPendingActivation());
        }
    }

    @Test
    @DisplayName("Test isActive")
    void test_isActive() throws Exception {
        for (HolidayStatusType v : HolidayStatusType.values()) {
            assertNotNull(v.isActive());
        }
    }
}