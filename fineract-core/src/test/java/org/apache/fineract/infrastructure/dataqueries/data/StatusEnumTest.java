package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StatusEnumTest {

    @Test
    @DisplayName("Test StatusEnum enum values")
    void testValues() throws Exception {
        StatusEnum[] vals = StatusEnum.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (StatusEnum v : vals) {
            assertEquals(v, StatusEnum.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (StatusEnum v : StatusEnum.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (StatusEnum v : StatusEnum.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toEnumOptionData")
    void test_toEnumOptionData() throws Exception {
        for (StatusEnum v : StatusEnum.values()) {
            assertNotNull(v.toEnumOptionData());
        }
    }

    @Test
    @DisplayName("Test toEnumOptionData")
    void test_toEnumOptionData() throws Exception {
        for (StatusEnum v : StatusEnum.values()) {
            assertNotNull(v.toEnumOptionData());
        }
    }

    @Test
    @DisplayName("Test toEnumOptionData")
    void test_toEnumOptionData() throws Exception {
        for (StatusEnum v : StatusEnum.values()) {
            assertNotNull(v.toEnumOptionData());
        }
    }
}