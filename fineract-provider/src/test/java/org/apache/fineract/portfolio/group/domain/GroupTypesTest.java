package org.apache.fineract.portfolio.group.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupTypesTest {

    @Test
    @DisplayName("Test GroupTypes enum values")
    void testValues() throws Exception {
        GroupTypes[] vals = GroupTypes.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (GroupTypes v : vals) {
            assertEquals(v, GroupTypes.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (GroupTypes v : GroupTypes.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getMinValue")
    void test_getMinValue() throws Exception {
        for (GroupTypes v : GroupTypes.values()) {
            assertNotNull(v.getMinValue());
        }
    }

    @Test
    @DisplayName("Test getMaxValue")
    void test_getMaxValue() throws Exception {
        for (GroupTypes v : GroupTypes.values()) {
            assertNotNull(v.getMaxValue());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (GroupTypes v : GroupTypes.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (GroupTypes v : GroupTypes.values()) {
            assertNotNull(v.getId());
        }
    }
}