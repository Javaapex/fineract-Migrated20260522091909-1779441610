package org.apache.fineract.portfolio.account.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionPriorityTest {

    @Test
    @DisplayName("Test StandingInstructionPriority enum values")
    void testValues() throws Exception {
        StandingInstructionPriority[] vals = StandingInstructionPriority.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (StandingInstructionPriority v : vals) {
            assertEquals(v, StandingInstructionPriority.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (StandingInstructionPriority v : StandingInstructionPriority.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (StandingInstructionPriority v : StandingInstructionPriority.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (StandingInstructionPriority v : StandingInstructionPriority.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (StandingInstructionPriority v : StandingInstructionPriority.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isHighPriority")
    void test_isHighPriority() throws Exception {
        for (StandingInstructionPriority v : StandingInstructionPriority.values()) {
            assertNotNull(v.isHighPriority());
        }
    }
}