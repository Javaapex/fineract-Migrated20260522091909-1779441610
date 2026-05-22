package org.apache.fineract.portfolio.account.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionTypeTest {

    @Test
    @DisplayName("Test StandingInstructionType enum values")
    void testValues() throws Exception {
        StandingInstructionType[] vals = StandingInstructionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (StandingInstructionType v : vals) {
            assertEquals(v, StandingInstructionType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (StandingInstructionType v : StandingInstructionType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (StandingInstructionType v : StandingInstructionType.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (StandingInstructionType v : StandingInstructionType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (StandingInstructionType v : StandingInstructionType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isFixedAmoutTransfer")
    void test_isFixedAmoutTransfer() throws Exception {
        for (StandingInstructionType v : StandingInstructionType.values()) {
            assertNotNull(v.isFixedAmoutTransfer());
        }
    }
}