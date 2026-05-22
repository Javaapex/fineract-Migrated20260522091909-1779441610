package org.apache.fineract.portfolio.group.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupingTypeStatusTest {

    @Test
    @DisplayName("Test GroupingTypeStatus enum values")
    void testValues() throws Exception {
        GroupingTypeStatus[] vals = GroupingTypeStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (GroupingTypeStatus v : vals) {
            assertEquals(v, GroupingTypeStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (GroupingTypeStatus v : GroupingTypeStatus.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (GroupingTypeStatus v : GroupingTypeStatus.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (GroupingTypeStatus v : GroupingTypeStatus.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (GroupingTypeStatus v : GroupingTypeStatus.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isPending")
    void test_isPending() throws Exception {
        for (GroupingTypeStatus v : GroupingTypeStatus.values()) {
            assertNotNull(v.isPending());
        }
    }
}